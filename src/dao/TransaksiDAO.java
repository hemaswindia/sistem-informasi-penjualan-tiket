package dao;

import config.KoneksiDB;
import model.Transaksi;
import model.Tiket;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class TransaksiDAO {

    private Connection conn = KoneksiDB.getConnection();

    // ==========================
    // SIMPAN TRANSAKSI
    // ==========================
    public boolean simpan(Transaksi transaksi) {

        try {

            TiketDAO tiketDAO = new TiketDAO();

            // Ambil data tiket
            Tiket tiket = tiketDAO.getById(transaksi.getIdTiket());

            if (tiket == null) {

                return false;

            }

            // Cek stok
            if (transaksi.getJumlah() > tiket.getStokTiket()) {

                return false;

            }

            // Hitung total
            double total = tiket.getHarga() * transaksi.getJumlah();

            transaksi.setTotal(total);

            // Simpan transaksi
            String sql = "INSERT INTO transaksi(id_tiket,jumlah,total) VALUES(?,?,?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, transaksi.getIdTiket());
            ps.setInt(2, transaksi.getJumlah());
            ps.setDouble(3, transaksi.getTotal());

            ps.executeUpdate();

            ps.close();

            // Kurangi stok
            tiketDAO.kurangiStok(
                    transaksi.getIdTiket(),
                    transaksi.getJumlah());

            return true;

        } catch (Exception e) {

            e.printStackTrace();

            return false;

        }

    }

    // ==========================
    // TAMPILKAN DATA TRANSAKSI
    // ==========================
    public ArrayList<Transaksi> getData() {

        ArrayList<Transaksi> list = new ArrayList<>();

        try {

            String sql =
                    "SELECT t.id_transaksi,"
                  + " tk.nama_tiket,"
                  + " t.jumlah,"
                  + " t.total "
                  + "FROM transaksi t "
                  + "JOIN tiket tk "
                  + "ON t.id_tiket=tk.id_tiket";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Transaksi tr = new Transaksi();

                tr.setIdTransaksi(
                        rs.getInt("id_transaksi"));

                tr.setNamaTiket(
                        rs.getString("nama_tiket"));

                tr.setJumlah(
                        rs.getInt("jumlah"));

                tr.setTotal(
                        rs.getDouble("total"));

                list.add(tr);

            }

            rs.close();
            ps.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return list;

    }

}