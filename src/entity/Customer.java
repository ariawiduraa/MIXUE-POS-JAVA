package entity;

import config.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Customer {
    private int id;
    private String name;
    private String phone;
    private int points;

    public Customer() {}

    public Customer(int id, String name, String phone, int points) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.points = points;
    }


    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public int getPoints() { return points; }
    public void setPoints(int points) { this.points = points; }


    
    public static List<Customer> getAll() {
        List<Customer> list = new ArrayList<>();
        try {
            Connection conn = DatabaseConnection.getConnection();
            ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM customers");
            while (rs.next()) {
                list.add(new Customer(rs.getInt("id"), rs.getString("name"), rs.getString("phone"), rs.getInt("points")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public boolean insert() {
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("INSERT INTO customers (name, phone, points) VALUES (?, ?, 0)");
            ps.setString(1, this.name);
            ps.setString(2, this.phone);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }

    public boolean update() {
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("UPDATE customers SET name=?, phone=? WHERE id=?");
            ps.setString(1, this.name);
            ps.setString(2, this.phone);
            ps.setInt(3, this.id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }

    public boolean delete() {
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("DELETE FROM customers WHERE id=?");
            ps.setInt(1, this.id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }
    public static int cariMember(String keyword) {
        int idKetemu = 0; 
        
        try {
            java.sql.Connection conn = config.DatabaseConnection.getConnection();
            
            
            String sqlPhone = "SELECT id FROM customers WHERE phone = ?";
            java.sql.PreparedStatement ps = conn.prepareStatement(sqlPhone);
            ps.setString(1, keyword);
            java.sql.ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                idKetemu = rs.getInt("id");
            } else {
               
                try {
                    int inputId = Integer.parseInt(keyword);
                    String sqlId = "SELECT id FROM customers WHERE id = ?";
                    java.sql.PreparedStatement ps2 = conn.prepareStatement(sqlId);
                    ps2.setInt(1, inputId);
                    java.sql.ResultSet rs2 = ps2.executeQuery();
                    
                    if (rs2.next()) {
                        idKetemu = rs2.getInt("id");
                    }
                } catch (NumberFormatException e) {

                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return idKetemu;
    }
}