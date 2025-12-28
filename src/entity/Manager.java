
package entity;

import config.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class Manager extends Employee {

    private String username;
    private String password;

    public Manager(int id, String fullName, String role, String username, String password) {
        super(id, fullName, role); 
        this.username = username;
        this.password = password;
    }
    

    public String getUsername() { return username; }
    public String getPassword() { return password; }


    @Override
    public boolean insert() {
        try {
            Connection conn = DatabaseConnection.getConnection();
            String sql = "INSERT INTO employees (username, password, full_name, role) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, this.username);
            ps.setString(2, this.password);
            ps.setString(3, super.fullName); 
            ps.setString(4, super.role);
            return ps.executeUpdate() > 0;
        } catch (Exception e) { return false; }
    }

 
    @Override
    public boolean update() {
        try {
            Connection conn = DatabaseConnection.getConnection();
            String sql = "UPDATE employees SET username=?, password=?, full_name=?, role=? WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, this.username);
            ps.setString(2, this.password);
            ps.setString(3, super.fullName);
            ps.setString(4, super.role);
            ps.setInt(5, super.id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) { return false; }
    }
}
