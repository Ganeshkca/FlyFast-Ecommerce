package com.ecom.DAO;

import java.sql.*;
import java.util.*;

import com.ecom.model.Product;
import com.ecom.util.DBConnection;

public class OrderDAO {

    // ✅ PLACE ORDER
    public boolean placeOrder(int userId, List<Product> cartItems) {

        Connection con = null;

        try {
            con = DBConnection.getConnection();
            con.setAutoCommit(false);

            // 1. Calculate total
            double totalAmount = 0;
            for (Product p : cartItems) {
                totalAmount += p.getPrice() * p.getQuantity();
            }

            // 2. Insert into orders
            String orderSql = "INSERT INTO orders(user_id, total_amount, status) VALUES (?, ?, 'PLACED')";
            PreparedStatement orderPs = con.prepareStatement(orderSql, Statement.RETURN_GENERATED_KEYS);

            orderPs.setInt(1, userId);
            orderPs.setDouble(2, totalAmount);
            orderPs.executeUpdate();

            // 3. Get order_id
            ResultSet rs = orderPs.getGeneratedKeys();
            int orderId = 0;

            if (rs.next()) {
                orderId = rs.getInt(1);
            }

            if (orderId == 0) {
                throw new Exception("Order creation failed");
            }

            // 4. Insert order_items
            String itemSql = "INSERT INTO order_items(order_id, product_id, quantity, price) VALUES (?,?,?,?)";
            PreparedStatement itemPs = con.prepareStatement(itemSql);

            for (Product p : cartItems) {
                itemPs.setInt(1, orderId);
                itemPs.setInt(2, p.getProductId());
                itemPs.setInt(3, p.getQuantity());
                itemPs.setDouble(4, p.getPrice());
                itemPs.addBatch();
            }

            itemPs.executeBatch();

            con.commit();
            con.setAutoCommit(true);

            return true;   // ✅ SUCCESS

        } catch (Exception e) {
            e.printStackTrace();

            try {
                if (con != null) {
                    con.rollback();
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }

            return false;  // ❌ FAILURE
        }
    }

    // ✅ GET ORDERS
    public List<String> getOrdersByUser(int userId) {

        List<String> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM orders WHERE user_id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                String order =
                        rs.getInt("order_id") + "|" +
                        rs.getDouble("total_amount") + "|" +
                        rs.getString("status") + "|" +
                        rs.getTimestamp("created_at");

                list.add(order);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    public List<Product> getOrderItems(int orderId) {

        List<Product> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT p.name, oi.quantity, oi.price " +
                         "FROM order_items oi " +
                         "JOIN products p ON oi.product_id = p.product_id " +
                         "WHERE oi.order_id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, orderId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Product p = new Product();

                p.setName(rs.getString("name"));
                p.setQuantity(rs.getInt("quantity"));
                p.setPrice(rs.getDouble("price"));

                list.add(p);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    public void updateOrderStatus(int orderId, String status) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "UPDATE orders SET status=? WHERE order_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, status);
            ps.setInt(2, orderId);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void cancelOrder(int orderId) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "UPDATE orders SET status='CANCELLED' WHERE order_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, orderId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public List<Map<String, Object>> getAllOrders() {

        List<Map<String, Object>> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM orders";
            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Map<String, Object> map = new HashMap<>();

                map.put("orderId", rs.getInt("order_id"));
                map.put("userId", rs.getInt("user_id"));
                map.put("total", rs.getDouble("total_amount"));
                map.put("status", rs.getString("status"));
                map.put("date", rs.getTimestamp("created_at"));

                list.add(map);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}