package view;

import dao.TiketDAO;
import dao.TransaksiDAO;
import model.Tiket;
import model.Transaksi;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class TransaksiForm extends JPanel {

    private JComboBox<Tiket> cbTiket;

    private JTextField txtHarga;
    private JTextField txtStok;
    private JTextField txtJumlah;
    private JTextField txtTotal;

    private JButton btnSimpan;
    private JButton btnReset;

    private JTable table;
    private DefaultTableModel model;

    private TiketDAO tiketDAO;
    private TransaksiDAO transaksiDAO;

    public TransaksiForm() {

        tiketDAO = new TiketDAO();
        transaksiDAO = new TransaksiDAO();

        initComponents();

        loadCombo();

        loadTable();

    }

    private void initComponents() {

        setLayout(new BorderLayout());

        JLabel title = new JLabel("TRANSAKSI PENJUALAN TIKET");
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));

        add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(6,2,10,10));

        form.setBorder(
                BorderFactory.createEmptyBorder(20,20,20,20));

        cbTiket = new JComboBox<>();

        txtHarga = new JTextField();
        txtHarga.setEditable(false);

        txtStok = new JTextField();
        txtStok.setEditable(false);

        txtJumlah = new JTextField();

        txtTotal = new JTextField();
        txtTotal.setEditable(false);

        form.add(new JLabel("Nama Tiket"));
        form.add(cbTiket);

        form.add(new JLabel("Harga"));
        form.add(txtHarga);

        form.add(new JLabel("Stok"));
        form.add(txtStok);

        form.add(new JLabel("Jumlah"));
        form.add(txtJumlah);

        form.add(new JLabel("Total"));
        form.add(txtTotal);

        btnSimpan = new JButton("Simpan");
        btnReset = new JButton("Reset");

        JPanel tombol = new JPanel();

        tombol.add(btnSimpan);
        tombol.add(btnReset);

        JPanel kiri = new JPanel(new BorderLayout());

        kiri.add(form,BorderLayout.CENTER);
        kiri.add(tombol,BorderLayout.SOUTH);

        add(kiri,BorderLayout.WEST);

        model = new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("Nama Tiket");
        model.addColumn("Jumlah");
        model.addColumn("Total");

        table = new JTable(model);

        add(new JScrollPane(table),BorderLayout.CENTER);

                // ==========================
        // EVENT COMBOBOX
        // ==========================

        cbTiket.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                if(cbTiket.getSelectedItem()!=null){

                    Tiket tiket=(Tiket)cbTiket.getSelectedItem();

                    txtHarga.setText(String.valueOf(tiket.getHarga()));

                    txtStok.setText(String.valueOf(tiket.getStokTiket()));

                }

            }

        });

        // ==========================
        // HITUNG TOTAL OTOMATIS
        // ==========================

        txtJumlah.addKeyListener(new KeyAdapter() {

            @Override
            public void keyReleased(KeyEvent e) {

                try{

                    if(cbTiket.getSelectedItem()==null) return;

                    Tiket tiket=(Tiket)cbTiket.getSelectedItem();

                    int jumlah=Integer.parseInt(txtJumlah.getText());

                    double total=jumlah*tiket.getHarga();

                    txtTotal.setText(String.valueOf(total));

                }catch(Exception ex){

                    txtTotal.setText("");

                }

            }

        });

        // ==========================
        // RESET
        // ==========================

        btnReset.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                resetForm();

            }

        });

        // ==========================
        // SIMPAN TRANSAKSI
        // ==========================

        btnSimpan.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                try{

                    if(cbTiket.getSelectedItem()==null){

                        JOptionPane.showMessageDialog(null,
                                "Pilih tiket dahulu");

                        return;

                    }

                    Tiket tiket=(Tiket)cbTiket.getSelectedItem();

                    int jumlah=
                            Integer.parseInt(txtJumlah.getText());

                    // ==========================
                    // CEK STOK
                    // ==========================

                    if(jumlah>tiket.getStokTiket()){

                        JOptionPane.showMessageDialog(null,
                                "Stok tiket tidak mencukupi!");

                        return;

                    }

                    Transaksi transaksi=new Transaksi();

                    transaksi.setIdTiket(
                            tiket.getIdTiket());

                    transaksi.setJumlah(jumlah);

                    boolean berhasil=
                            transaksiDAO.simpan(transaksi);

                    if(berhasil){

                        JOptionPane.showMessageDialog(null,
                                "Transaksi berhasil");

                        loadCombo();

                        loadTable();

                        resetForm();

                    }else{

                        JOptionPane.showMessageDialog(null,
                                "Transaksi gagal");

                    }

                }catch(Exception ex){

                    ex.printStackTrace();

                }

            }

        });

    }
        // ==========================
    // LOAD COMBOBOX
    // ==========================

    private void loadCombo() {

        cbTiket.removeAllItems();

        ArrayList<Tiket> list = tiketDAO.getData();

        for (Tiket tiket : list) {

            cbTiket.addItem(tiket);

        }

    }

    // ==========================
    // LOAD TABLE TRANSAKSI
    // ==========================

    private void loadTable() {

        model.setRowCount(0);

        ArrayList<Transaksi> list =
                transaksiDAO.getData();

        for (Transaksi tr : list) {

            model.addRow(new Object[]{

                    tr.getIdTransaksi(),
                    tr.getNamaTiket(),
                    tr.getJumlah(),
                    tr.getTotal()

            });

        }

    }

    // ==========================
    // RESET FORM
    // ==========================

    private void resetForm() {

    // Kosongkan input
    txtJumlah.setText("");
    txtHarga.setText("");
    txtStok.setText("");
    txtTotal.setText("");

    // Kembalikan ComboBox ke item pertama
    if (cbTiket.getItemCount() > 0) {
        cbTiket.setSelectedIndex(0);

        Tiket tiket = (Tiket) cbTiket.getSelectedItem();

        if (tiket != null) {
            txtHarga.setText(String.valueOf(tiket.getHarga()));
            txtStok.setText(String.valueOf(tiket.getStokTiket()));
        }
    }

    txtJumlah.requestFocus();
}
}