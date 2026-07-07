package view;

import javax.swing.*;
import java.awt.*;

public class AboutUsForm extends JPanel{

    public AboutUsForm(){

        setLayout(new BorderLayout());

        JTextArea area=new JTextArea();

        area.setEditable(false);

        area.setText(
                "KELOMPOK\n\n"+
                "1. Kadek Hemawan Raditya Windia\n"+
                "250030492"+
                "2. Gusti Ngurah Agung Guna Apriawan"+
                "250030488"
               );

        add(area);

    }

}