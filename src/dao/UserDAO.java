package dao;

import config.KoneksiDB;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

    public boolean login(String username, String password) {

    boolean status = false;

    try {

        Connection conn = KoneksiDB.getConnection();

        System.out.println("Username = " + username);
        System.out.println("Password = " + password);

        String sql = "SELECT * FROM user WHERE username=? AND password=?";

        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, username);
        ps.setString(2, password);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("Login Berhasil");
            status = true;
        } else {
            System.out.println("Data tidak ditemukan di database");
        }

        rs.close();
        ps.close();

    } catch (Exception e) {
        e.printStackTrace();
    }

    return status;
}
}