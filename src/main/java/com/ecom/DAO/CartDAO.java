package com.ecom.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.ecom.model.Product;
import com.ecom.util.DBConnection;

public class CartDAO {
	public boolean addToCart(int userId, int productId) {

		boolean status = false;

		try {
		    Connection con = DBConnection.getConnection();

		    // 1. Check if product already exists in cart
		    String checkSql = "SELECT quantity FROM cart WHERE user_id=? AND product_id=?";
		    PreparedStatement checkPs = con.prepareStatement(checkSql);
		    checkPs.setInt(1, userId);
		    checkPs.setInt(2, productId);

		    ResultSet rs = checkPs.executeQuery();

		    if (rs.next()) {
		        // 2. If exists → UPDATE quantity
		        String updateSql = "UPDATE cart SET quantity = quantity + 1 WHERE user_id=? AND product_id=?";
		        PreparedStatement updatePs = con.prepareStatement(updateSql);
		        updatePs.setInt(1, userId);
		        updatePs.setInt(2, productId);
		        updatePs.executeUpdate();
		        status = true;

		    } else {
		        // 3. If not exists → INSERT
		        String insertSql = "INSERT INTO cart(user_id, product_id, quantity) VALUES (?,?,1)";
		        PreparedStatement insertPs = con.prepareStatement(insertSql);
		        insertPs.setInt(1, userId);
		        insertPs.setInt(2, productId);

		        insertPs.executeUpdate();
		        status = true;
		    }

		} catch (Exception e) {
		    e.printStackTrace();
		}

		return status;
	
		}


public List<Product> getCartItems(int userId) {

    List<Product> list = new ArrayList<>();

    try {
        Connection con = DBConnection.getConnection();

       // String sql = "SELECT p.* FROM cart c JOIN products p ON c.product_id = p.product_id WHERE c.user_id = ?";
        String sql = "SELECT p.*, c.quantity FROM cart c JOIN products p ON c.product_id = p.product_id WHERE c.user_id = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, userId);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Product p = new Product();

            p.setProductId(rs.getInt("product_id"));
            p.setName(rs.getString("name"));
            p.setDescription(rs.getString("description"));
            p.setPrice(rs.getDouble("price"));
            p.setStock(rs.getInt("stock_quantity"));
            p.setQuantity(rs.getInt("quantity"));
            p.setImageUrl(rs.getString("image_url"));

            list.add(p);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}

public void decreaseQuantity(int userId, int productId) {

    try {
        Connection con = DBConnection.getConnection();

        // Check quantity
        String check = "SELECT quantity FROM cart WHERE user_id=? AND product_id=?";
        PreparedStatement ps1 = con.prepareStatement(check);
        ps1.setInt(1, userId);
        ps1.setInt(2, productId);

        ResultSet rs = ps1.executeQuery();

        if (rs.next()) {
            int qty = rs.getInt("quantity");

            if (qty > 1) {
                String update = "UPDATE cart SET quantity = quantity - 1 WHERE user_id=? AND product_id=?";
                PreparedStatement ps2 = con.prepareStatement(update);
                ps2.setInt(1, userId);
                ps2.setInt(2, productId);
                ps2.executeUpdate();
            } else {
                String delete = "DELETE FROM cart WHERE user_id=? AND product_id=?";
                PreparedStatement ps3 = con.prepareStatement(delete);
                ps3.setInt(1, userId);
                ps3.setInt(2, productId);
                ps3.executeUpdate();
            }
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}


public void clearCart(int userId) {

    try {
        Connection con = DBConnection.getConnection();

        String sql = "DELETE FROM cart WHERE user_id=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, userId);
        ps.executeUpdate();

    } catch (Exception e) {
        e.printStackTrace();
    }
}


}
