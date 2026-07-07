package view;

import dao.UserDAO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginForm extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private JButton btnExit;

    UserDAO dao = new UserDAO();

    public LoginForm() {

        setTitle("Login Sistem Penjualan Tiket");
        setSize(400,250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();

        c.insets = new Insets(10,10,10,10);

        JLabel lblTitle = new JLabel("LOGIN");
        lblTitle.setFont(new Font("Arial",Font.BOLD,20));

        c.gridx=0;
        c.gridy=0;
        c.gridwidth=2;
        panel.add(lblTitle,c);

        c.gridwidth=1;

        c.gridx=0;
        c.gridy=1;
        panel.add(new JLabel("Username"),c);

        txtUsername=new JTextField(15);

        c.gridx=1;
        panel.add(txtUsername,c);

        c.gridx=0;
        c.gridy=2;
        panel.add(new JLabel("Password"),c);

        txtPassword=new JPasswordField(15);

        c.gridx=1;
        panel.add(txtPassword,c);

        btnLogin=new JButton("Login");
        btnExit=new JButton("Exit");

        JPanel pButton=new JPanel();

        pButton.add(btnLogin);
        pButton.add(btnExit);

        c.gridx=0;
        c.gridy=3;
        c.gridwidth=2;

        panel.add(pButton,c);

        add(panel);

        btnLogin.addActionListener(new ActionListener(){

            @Override
            public void actionPerformed(ActionEvent e){

                login();

            }

        });

        btnExit.addActionListener(e->System.exit(0));

    }

    private void login(){

        String username=txtUsername.getText();

        String password=String.valueOf(txtPassword.getPassword());

        boolean status=dao.login(username,password);

        if(status){

            JOptionPane.showMessageDialog(this,
                    "Login Berhasil");

            dispose();

            new MainMenu().setVisible(true);

        }

        else{

            JOptionPane.showMessageDialog(this,
                    "Username / Password Salah");

        }

    }

}