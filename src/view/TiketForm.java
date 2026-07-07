package view;

import dao.TiketDAO;
import model.Tiket;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class TiketForm extends JPanel {

    private JTextField txtId;
    private JTextField txtNama;
    private JTextField txtHarga;
    private JTextField txtStok;

    private JButton btnSimpan;
    private JButton btnUbah;
    private JButton btnHapus;
    private JButton btnReset;

    private JTable table;
    private DefaultTableModel model;

    private TiketDAO dao;

    public TiketForm() {

        dao = new TiketDAO();

        initComponents();

        loadData();

    }

    private void initComponents() {

        setLayout(new BorderLayout());

        JLabel lblJudul = new JLabel("MASTER DATA TIKET");
        lblJudul.setHorizontalAlignment(SwingConstants.CENTER);
        lblJudul.setFont(new Font("Arial", Font.BOLD, 24));

        add(lblJudul, BorderLayout.NORTH);

        JPanel panelForm = new JPanel();
        panelForm.setLayout(new GridLayout(5,2,10,10));

        panelForm.setBorder(
                BorderFactory.createEmptyBorder(20,20,20,20));

        txtId = new JTextField();
        txtNama = new JTextField();
        txtHarga = new JTextField();
        txtStok = new JTextField();

        txtId.setEditable(false);

        panelForm.add(new JLabel("ID Tiket"));
        panelForm.add(txtId);

        panelForm.add(new JLabel("Nama Tiket"));
        panelForm.add(txtNama);

        panelForm.add(new JLabel("Harga"));
        panelForm.add(txtHarga);

        panelForm.add(new JLabel("Stok"));
        panelForm.add(txtStok);

        JPanel panelButton = new JPanel();

        btnSimpan = new JButton("Simpan");
        btnUbah = new JButton("Ubah");
        btnHapus = new JButton("Hapus");
        btnReset = new JButton("Reset");

        panelButton.add(btnSimpan);
        panelButton.add(btnUbah);
        panelButton.add(btnHapus);
        panelButton.add(btnReset);

        JPanel kiri = new JPanel(new BorderLayout());

        kiri.add(panelForm,BorderLayout.CENTER);
        kiri.add(panelButton,BorderLayout.SOUTH);

        add(kiri,BorderLayout.WEST);

        model = new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("Nama Tiket");
        model.addColumn("Harga");
        model.addColumn("Stok");

        table = new JTable(model);

        JScrollPane scroll = new JScrollPane(table);

        add(scroll,BorderLayout.CENTER);

                // ==========================
        // EVENT TOMBOL SIMPAN
        // ==========================

        btnSimpan.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                try {

                    Tiket tiket = new Tiket();

                    tiket.setNamaTiket(txtNama.getText());

                    tiket.setHarga(
                            Double.parseDouble(txtHarga.getText()));

                    tiket.setStokTiket(
                            Integer.parseInt(txtStok.getText()));

                    dao.simpan(tiket);

                    JOptionPane.showMessageDialog(null,
                            "Data berhasil disimpan.");

                    resetForm();

                    loadData();

                } catch (Exception ex) {

                    JOptionPane.showMessageDialog(null,
                            "Input tidak valid!");

                }

            }
        });

        // ==========================
        // EVENT RESET
        // ==========================

        btnReset.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                resetForm();

            }

        });

        // ==========================
        // EVENT PILIH DATA TABEL
        // ==========================

        table.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                int baris = table.getSelectedRow();

                txtId.setText(
                        model.getValueAt(baris,0).toString());

                txtNama.setText(
                        model.getValueAt(baris,1).toString());

                txtHarga.setText(
                        model.getValueAt(baris,2).toString());

                txtStok.setText(
                        model.getValueAt(baris,3).toString());

            }

        });

        // ==========================
        // EVENT UPDATE
        // ==========================

        btnUbah.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                try {

                    Tiket tiket = new Tiket();

                    tiket.setIdTiket(
                            Integer.parseInt(txtId.getText()));

                    tiket.setNamaTiket(txtNama.getText());

                    tiket.setHarga(
                            Double.parseDouble(txtHarga.getText()));

                    tiket.setStokTiket(
                            Integer.parseInt(txtStok.getText()));

                    dao.update(tiket);

                    JOptionPane.showMessageDialog(null,
                            "Data berhasil diubah.");

                    resetForm();

                    loadData();

                } catch (Exception ex) {

                    ex.printStackTrace();

                }

            }

        });

        // ==========================
        // EVENT DELETE
        // ==========================

        btnHapus.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                if(txtId.getText().equals("")){

                    JOptionPane.showMessageDialog(null,
                            "Pilih data dahulu.");

                    return;

                }

                int jawab = JOptionPane.showConfirmDialog(
                        null,
                        "Yakin ingin menghapus data?",
                        "Konfirmasi",
                        JOptionPane.YES_NO_OPTION);

                if(jawab==JOptionPane.YES_OPTION){

                    dao.hapus(
                            Integer.parseInt(txtId.getText()));

                    JOptionPane.showMessageDialog(null,
                            "Data berhasil dihapus.");

                    resetForm();

                    loadData();

                }

            }

        });

    }

    // ==========================
    // LOAD DATA KE JTABLE
    // ==========================

    private void loadData() {

        model.setRowCount(0);

        try {

            java.util.ArrayList<Tiket> list = dao.getData();

            for (Tiket tiket : list) {

                Object[] row = {

                    tiket.getIdTiket(),
                    tiket.getNamaTiket(),
                    tiket.getHarga(),
                    tiket.getStokTiket()

                };

                model.addRow(row);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

    // ==========================
    // RESET FORM
    // ==========================

    private void resetForm() {

        txtId.setText("");
        txtNama.setText("");
        txtHarga.setText("");
        txtStok.setText("");

        txtNama.requestFocus();

    }

}
