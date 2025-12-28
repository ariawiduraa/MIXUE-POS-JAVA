package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class DatabaseConnection {
    private static Connection conn;
    
    public static Connection getConnection() {
        if (conn == null) {
            try {
                // Sesuaikan user/pass jika Laragon Anda berbeda
                String url = "jdbc:mysql://localhost:3306/db_mixue";
                String user = "root";
                String password = ""; 
                
                DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
                conn = DriverManager.getConnection(url, user, password);
                System.out.println("Koneksi Berhasil!"); // Untuk cek di console
            } catch (SQLException e) {
                System.out.println("Koneksi Gagal: " + e.getMessage());
            }
        }
        return conn;
    }
}