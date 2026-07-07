package view;

import javax.swing.*;
import java.awt.*;

public class MainMenu extends JFrame{

    CardLayout card=new CardLayout();

    JPanel panelUtama=new JPanel(card);

    public MainMenu(){

        setTitle("Sistem Informasi Penjualan Tiket");

        setSize(900,600);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JMenuBar menuBar=new JMenuBar();

        JMenu master=new JMenu("Master");

        JMenu transaksi=new JMenu("Transaksi");

        JMenu help=new JMenu("Help");

        JMenu akun=new JMenu("Akun");

        JMenuItem tiket=new JMenuItem("Master Tiket");

        JMenuItem jual=new JMenuItem("Penjualan");

        JMenuItem about=new JMenuItem("About Us");

        JMenuItem logout=new JMenuItem("Logout");

        master.add(tiket);

        transaksi.add(jual);

        help.add(about);

        akun.add(logout);

        menuBar.add(master);

        menuBar.add(transaksi);

        menuBar.add(help);

        menuBar.add(akun);

        setJMenuBar(menuBar);

        panelUtama.add(new JLabel("SELAMAT DATANG",
                SwingConstants.CENTER),"HOME");

        add(panelUtama);

        tiket.addActionListener(e->{

            panelUtama.removeAll();

            panelUtama.add(new TiketForm());

            panelUtama.revalidate();

            panelUtama.repaint();

        });

        jual.addActionListener(e->{

            panelUtama.removeAll();

            panelUtama.add(new TransaksiForm());

            panelUtama.revalidate();

            panelUtama.repaint();

        });

        about.addActionListener(e->{

            panelUtama.removeAll();

            panelUtama.add(new AboutUsForm());

            panelUtama.revalidate();

            panelUtama.repaint();

        });

        logout.addActionListener(e->{

            dispose();

            new LoginForm().setVisible(true);

        });

    }

}