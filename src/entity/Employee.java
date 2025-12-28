package entity;

import config.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Employee {
    protected int id;
    protected String fullName;
    protected String role;


    public Employee() {}

    public Employee(int id, String fullName, String role) {
        this.id = id;
        this.fullName = fullName;
        this.role = role;
    }


    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

//login
    public static Employee login(String userInput, String passInput) {
        Employee emp = null;
        try {
            Connection conn = DatabaseConnection.getConnection();
            String query = "SELECT * FROM employees WHERE username = ? AND password = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, userInput);
            ps.setString(2, passInput);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("full_name");
                String role = rs.getString("role");
                
                String dbUser = rs.getString("username");
                String dbPass = rs.getString("password");

                if (role.equalsIgnoreCase("Manager")) {
                    emp = new Manager(id, name, role, dbUser, dbPass);
                } else if (role.equalsIgnoreCase("Cashier")) {
                    emp = new Cashier(id, name, role, dbUser, dbPass);
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
        return emp;
    }


    public boolean insert() {
        try {
            Connection conn = DatabaseConnection.getConnection();
            String sql = "INSERT INTO employees (username, password, full_name, role) VALUES (NULL, NULL, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, this.fullName);
            ps.setString(2, this.role);
            return ps.executeUpdate() > 0;
        } catch (Exception e) { return false; }
    }


    public boolean update() {
        try {
            Connection conn = DatabaseConnection.getConnection();
            String sql = "UPDATE employees SET username=NULL, password=NULL, full_name=?, role=? WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, this.fullName);
            ps.setString(2, this.role);
            ps.setInt(3, this.id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) { return false; }
    }


    public boolean delete() {
        try {
            Connection conn = DatabaseConnection.getConnection();
            String sql = "DELETE FROM employees WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, this.id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) { return false; }
    }
    

    public static List<Employee> getAll() {
        List<Employee> list = new ArrayList<>();
        try {
            Connection conn = DatabaseConnection.getConnection();
            ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM employees");
            while (rs.next()) {
                String role = rs.getString("role");
                int id = rs.getInt("id");
                String name = rs.getString("full_name");
                
                if (role.equalsIgnoreCase("Manager")) {
                    list.add(new Manager(id, name, role, rs.getString("username"), rs.getString("password")));
                } else if (role.equalsIgnoreCase("Cashier")) {
                    list.add(new Cashier(id, name, role, rs.getString("username"), rs.getString("password")));
                } else {
                    list.add(new Employee(id, name, role));
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }
}