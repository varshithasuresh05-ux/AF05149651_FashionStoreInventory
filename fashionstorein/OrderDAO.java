package fashionstorein;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderDAO {

    public void addOrder(Order order) {
        String sql = "INSERT INTO Orders (product_id, quantity, order_date) VALUES (?, ?, ?)";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBConnection.getConnection();
            if (conn != null) {
                ps = conn.prepareStatement(sql);
                ps.setInt(1, order.getProductId());
                ps.setInt(2, order.getQuantity());
                ps.setDate(3, order.getOrderDate());
                ps.executeUpdate();
                System.out.println("Order added successfully.");
            }
        } catch (SQLException e) {
            System.out.println("Error adding order!");
            e.printStackTrace();
        } finally {
            try { if (ps != null) ps.close(); if (conn != null) conn.close(); } catch (SQLException e) { e.printStackTrace(); }
        }
    }

    public List<Order> getAllOrders() {
        List<Order> orders = new ArrayList<>();
        String sql = "SELECT * FROM Orders";
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        try {
            conn = DBConnection.getConnection();
            if (conn != null) {
                stmt = conn.createStatement();
                rs = stmt.executeQuery(sql);
                while (rs.next()) {
                    Order o = new Order();
                    o.setOrderId(rs.getInt("order_id"));
                    o.setProductId(rs.getInt("product_id"));
                    o.setQuantity(rs.getInt("quantity"));
                    o.setOrderDate(rs.getDate("order_date"));
                    orders.add(o);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error fetching orders!");
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); if (stmt != null) stmt.close(); if (conn != null) conn.close(); } catch (SQLException e) { e.printStackTrace(); }
        }
        return orders;
    }
}