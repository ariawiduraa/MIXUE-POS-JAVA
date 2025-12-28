package entity;

import config.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;

public class Transaction {

    private ArrayList<CartItem> items;
    private double totalAmount;
    

    public Transaction() {
        this.items = new ArrayList<>();
        this.totalAmount = 0;
    }


    public static class CartItem {
        public int menuId;
        public String menuName;
        public double price;
        public int qty;
        
        public CartItem(int id, String name, double price, int qty) {
            this.menuId = id;
            this.menuName = name;
            this.price = price;
            this.qty = qty;
        }
        
        public double getSubtotal() { return price * qty; }
    }


    public void addItem(int id, String name, double price, int qty) {
        CartItem newItem = new CartItem(id, name, price, qty);
        this.items.add(newItem);
        calculateTotal(); 
    }

    private void calculateTotal() {
        this.totalAmount = 0;
        for (CartItem item : items) {
            this.totalAmount += item.getSubtotal();
        }
    }


    public double getTotal() {
        return this.totalAmount;
    }
    
    public ArrayList<CartItem> getItems() {
        return this.items;
    }

 
    public void clear() {
        this.items.clear();
        this.totalAmount = 0;
    }


  public boolean save(int employeeId, int customerId, double payment) {
        if (items.isEmpty()) return false;

        Connection conn = DatabaseConnection.getConnection();
        try {
            conn.setAutoCommit(false);
            

            String sqlHeader = "INSERT INTO transactions (total_amount, payment_method, employee_id, customer_id) VALUES (?, 'Cash', ?, ?)";
            PreparedStatement psHeader = conn.prepareStatement(sqlHeader, Statement.RETURN_GENERATED_KEYS);
            psHeader.setDouble(1, this.totalAmount);
            psHeader.setInt(2, employeeId);
            
            if (customerId > 0) {
                psHeader.setInt(3, customerId);
            } else {
                psHeader.setNull(3, java.sql.Types.INTEGER);
            }
            
            psHeader.executeUpdate();
            

            ResultSet rs = psHeader.getGeneratedKeys();
            int transId = 0;
            if (rs.next()) transId = rs.getInt(1);
            

            String sqlDetail = "INSERT INTO transaction_details (transaction_id, menu_id, qty, subtotal) VALUES (?, ?, ?, ?)";
            PreparedStatement psDetail = conn.prepareStatement(sqlDetail);
            String sqlStock = "UPDATE menu SET stock = stock - ? WHERE id = ?";
            PreparedStatement psStock = conn.prepareStatement(sqlStock);
            
            for (CartItem item : items) {
                psDetail.setInt(1, transId);
                psDetail.setInt(2, item.menuId);
                psDetail.setInt(3, item.qty);
                psDetail.setDouble(4, item.getSubtotal());
                psDetail.addBatch();
                
                psStock.setInt(1, item.qty);    
                psStock.setInt(2, item.menuId); 
                psStock.addBatch();     
            }
            
            psDetail.executeBatch();
            psStock.executeBatch();  
            

            if (customerId > 0) {
                int pointsEarned = (int) (this.totalAmount / 10000); 
                
                if (pointsEarned > 0) {
                    String sqlPoint = "UPDATE customers SET points = points + ? WHERE id = ?";
                    PreparedStatement psPoint = conn.prepareStatement(sqlPoint);
                    psPoint.setInt(1, pointsEarned);
                    psPoint.setInt(2, customerId);
                    psPoint.executeUpdate();
                }
            }
            
            conn.commit();
            conn.setAutoCommit(true);
            return true;
            
        } catch (Exception e) {
            try { conn.rollback(); } catch (SQLException ex) {}
            e.printStackTrace();
            return false;
        }
    }

    public static ArrayList<Object[]> getHistory() {
        ArrayList<Object[]> list = new ArrayList<>();
        String query = "SELECT t.id, t.transaction_date, t.total_amount, e.full_name " +
                       "FROM transactions t " +
                       "JOIN employees e ON t.employee_id = e.id " +
                       "ORDER BY t.transaction_date DESC";
        
        try {
            Connection conn = DatabaseConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            
            while (rs.next()) {
                list.add(new Object[]{
                    rs.getInt("id"),
                    rs.getString("transaction_date"), 
                    rs.getDouble("total_amount"),
                    rs.getString("full_name")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }


    public static ArrayList<Object[]> getTransactionDetails(int transId) {
        ArrayList<Object[]> list = new ArrayList<>();
        String query = "SELECT m.name, d.qty, d.subtotal " +
                       "FROM transaction_details d " +
                       "JOIN menu m ON d.menu_id = m.id " +
                       "WHERE d.transaction_id = ?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, transId);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                list.add(new Object[]{
                    rs.getString("name"),
                    rs.getInt("qty"),
                    rs.getDouble("subtotal")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    

    public void removeItem(int index) {
        if (index >= 0 && index < items.size()) {
            items.remove(index); 
            calculateTotal();    
        }
    }
    
}

