package config;

import java.sql.Connection;
import java.sql.DriverManager;

public class KoneksiDB {

    private static Connection conn;

    public static Connection getConnection() {

        try {

            if (conn == null || conn.isClosed()) {

                Class.forName("com.mysql.cj.jdbc.Driver");

                String url = "jdbc:mysql://localhost:3306/db_tiket";
                String user = "root";
                String pass = "";

                conn = DriverManager.getConnection(url, user, pass);

                System.out.println("Database Connected");

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return conn;
    }
}