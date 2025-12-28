package entity;

import config.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Menu {
    private int id;
    private String name;
    private String category;
    private double price;
    private int stock;


    public Menu() {}


    public Menu(int id, String name, String category, double price, int stock) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.stock = stock;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }


    public static List<Menu> getAll() {
        List<Menu> listMenu = new ArrayList<>();
        String query = "SELECT * FROM menu";
        try {
            Connection conn = DatabaseConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            while (rs.next()) {
                Menu m = new Menu(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("category"),
                    rs.getDouble("price"),
                    rs.getInt("stock")
                );
                listMenu.add(m);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return listMenu;
    }


    public boolean insert() {
        String query = "INSERT INTO menu (name, category, price, stock) VALUES (?, ?, ?, ?)";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, this.name);
            ps.setString(2, this.category);
            ps.setDouble(3, this.price);
            ps.setInt(4, this.stock);
            ps.executeUpdate();
            return true; 
        } catch (SQLException e) {
            e.printStackTrace();
            return false; 
        }
    }


    public boolean update() {
        String query = "UPDATE menu SET name=?, category=?, price=?, stock=? WHERE id=?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, this.name);
            ps.setString(2, this.category);
            ps.setDouble(3, this.price);
            ps.setInt(4, this.stock);
            ps.setInt(5, this.id);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    public boolean delete() {
        String query = "DELETE FROM menu WHERE id=?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, this.id);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
    

