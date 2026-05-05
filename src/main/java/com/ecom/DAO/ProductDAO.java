package com.ecom.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.ecom.model.Product;
import com.ecom.util.DBConnection;

public class ProductDAO {

public boolean addProduct(Product product) {

    boolean status = false;

    try {
        Connection con = DBConnection.getConnection();

        //String query = "INSERT INTO products(name, description, price, stock, image_url, vendor_id) VALUES (?,?,?,?,?,?)";
        String query = "INSERT INTO products(name, description, price, stock_quantity, image_url, vendor_id, category_id) VALUES (?,?,?,?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setString(1, product.getName());
        ps.setString(2, product.getDescription());
        ps.setDouble(3, product.getPrice());
        ps.setInt(4, product.getStock()); // maps to stock_quantity
        ps.setString(5, product.getImageUrl());
        ps.setInt(6, product.getVendorId());
        ps.setInt(7, product.getCategoryId()); // NEW

        int row = ps.executeUpdate();

        if (row > 0) {
            status = true;
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return status;
}

public List<Product> getAllProducts() {


List<Product> list = new ArrayList<>();

try {
    Connection con = DBConnection.getConnection();

    String sql = "SELECT * FROM products";
    PreparedStatement ps = con.prepareStatement(sql);
    ResultSet rs = ps.executeQuery();

    while (rs.next()) {
        Product p = new Product();
        p.setProductId(rs.getInt("product_id"));
        p.setName(rs.getString("name"));
        p.setDescription(rs.getString("description"));
        p.setPrice(rs.getDouble("price"));
        p.setStock(rs.getInt("stock_quantity"));
        p.setImageUrl(rs.getString("image_url"));
        p.setCategoryId(rs.getInt("category_id"));
        p.setVendorId(rs.getInt("vendor_id"));

        list.add(p);
    }

} catch (Exception e) {
    e.printStackTrace();
}

return list;


}
public List<Product> searchProducts(String keyword) {

    List<Product> list = new ArrayList<>();

    try {
        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM products WHERE name LIKE ? OR description LIKE ?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, "%" + keyword + "%");
        ps.setString(2, "%" + keyword + "%");

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Product p = new Product();

            p.setProductId(rs.getInt("product_id"));
            p.setName(rs.getString("name"));
            p.setDescription(rs.getString("description"));
            p.setPrice(rs.getDouble("price"));
            p.setStock(rs.getInt("stock_quantity"));
            p.setImageUrl(rs.getString("image_url"));

            list.add(p);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}

public List<Product> getProductsByCategory(int categoryId) {

    List<Product> list = new ArrayList<>();

    try {
        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM products WHERE category_id=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, categoryId);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Product p = new Product();

            p.setProductId(rs.getInt("product_id"));
            p.setName(rs.getString("name"));
            p.setDescription(rs.getString("description"));
            p.setPrice(rs.getDouble("price"));
            p.setStock(rs.getInt("stock_quantity"));
            p.setImageUrl(rs.getString("image_url"));
            p.setCategoryId(rs.getInt("category_id"));

            list.add(p);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}
public List<Product> getProductsByVendor(int vendorId) {

    List<Product> list = new ArrayList<>();

    try {
        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM products WHERE vendor_id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, vendorId);

        ResultSet rs = ps.executeQuery();

        while(rs.next()){
            Product p = new Product();

            p.setProductId(rs.getInt("product_id"));
            p.setName(rs.getString("name"));
            p.setPrice(rs.getDouble("price"));
            p.setImageUrl(rs.getString("image_url"));

            list.add(p);
        }

    } catch(Exception e){
        e.printStackTrace();
    }

    return list;
}


}
