package dao;

import config.KoneksiDB;
import model.Tiket;

import java.sql.*;
import java.util.ArrayList;

public class TiketDAO {

    private Connection conn = KoneksiDB.getConnection();

    // ==========================
    // SIMPAN
    // ==========================

    public void simpan(Tiket tiket) {

        try {

            String sql =
                    "INSERT INTO tiket(nama_tiket,harga,stok_tiket) VALUES(?,?,?)";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, tiket.getNamaTiket());
            ps.setDouble(2, tiket.getHarga());
            ps.setInt(3, tiket.getStokTiket());

            ps.executeUpdate();

            ps.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

    // ==========================
    // TAMPILKAN SEMUA DATA
    // ==========================

    public ArrayList<Tiket> getData() {

        ArrayList<Tiket> list = new ArrayList<>();

        try {

            Statement st = conn.createStatement();

            ResultSet rs =
                    st.executeQuery("SELECT * FROM tiket");

            while (rs.next()) {

                Tiket tiket = new Tiket();

                tiket.setIdTiket(rs.getInt("id_tiket"));
                tiket.setNamaTiket(rs.getString("nama_tiket"));
                tiket.setHarga(rs.getDouble("harga"));
                tiket.setStokTiket(rs.getInt("stok_tiket"));

                list.add(tiket);

            }

            rs.close();
            st.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return list;

    }

    // ==========================
    // UPDATE
    // ==========================

    public void update(Tiket tiket) {

        try {

            String sql =
                    "UPDATE tiket SET nama_tiket=?,harga=?,stok_tiket=? WHERE id_tiket=?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, tiket.getNamaTiket());
            ps.setDouble(2, tiket.getHarga());
            ps.setInt(3, tiket.getStokTiket());
            ps.setInt(4, tiket.getIdTiket());

            ps.executeUpdate();

            ps.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

    // ==========================
    // HAPUS
    // ==========================

    public void hapus(int id) {

        try {

            String sql =
                    "DELETE FROM tiket WHERE id_tiket=?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            ps.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }
    public Tiket getById(int id) {

    Tiket tiket = null;

    try {

        String sql = "SELECT * FROM tiket WHERE id_tiket=?";

        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            tiket = new Tiket();

            tiket.setIdTiket(rs.getInt("id_tiket"));
            tiket.setNamaTiket(rs.getString("nama_tiket"));
            tiket.setHarga(rs.getDouble("harga"));
            tiket.setStokTiket(rs.getInt("stok_tiket"));

        }

    } catch (Exception e) {

        e.printStackTrace();

    }

    return tiket;

}
public void kurangiStok(int idTiket, int jumlah) {

    try {

        String sql =
        "UPDATE tiket SET stok_tiket = stok_tiket - ? WHERE id_tiket=?";

        PreparedStatement ps =
        conn.prepareStatement(sql);

        ps.setInt(1, jumlah);
        ps.setInt(2, idTiket);

        ps.executeUpdate();

    } catch (Exception e) {

        e.printStackTrace();

    }

}

}