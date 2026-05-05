package com.ecom.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;

import com.ecom.util.DBConnection;

public class CategoryDAO {


public Map<Integer, String> getAllCategories() {

    Map<Integer, String> categories = new HashMap<>();

    try {
        Connection con = DBConnection.getConnection();

        String query = "SELECT category_id, name FROM categories";
        PreparedStatement ps = con.prepareStatement(query);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            categories.put(
                rs.getInt("category_id"),
                rs.getString("name")
            );
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return categories;
}


}
