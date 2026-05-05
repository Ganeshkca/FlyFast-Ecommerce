package com.ecom.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.ecom.model.Address;
import com.ecom.util.DBConnection;

public class AddressDAO {

    public void saveAddress(int userId, String street, String city, String state, String country, String zipcode) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO address(user_id, street, city, state, country, zipcode) VALUES (?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, userId);
            ps.setString(2, street);
            ps.setString(3, city);
            ps.setString(4, state);
            ps.setString(5, country);
            ps.setString(6, zipcode);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public Address getAddressByUserId(int userId) {

        Address address = null;

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM address WHERE user_id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                address = new Address();

                address.setUserId(rs.getInt("user_id"));
                address.setStreet(rs.getString("street"));
                address.setCity(rs.getString("city"));
                address.setState(rs.getString("state"));
                address.setCountry(rs.getString("country"));
                address.setZipcode(rs.getString("zipcode"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return address;
    }
    public void updateAddress(int userId, String street, String city, String state, String zipcode) {

        try {
            Connection con = DBConnection.getConnection();

            // Step 1: check if address exists
            String checkSql = "SELECT * FROM address WHERE user_id=?";
            PreparedStatement checkPs = con.prepareStatement(checkSql);
            checkPs.setInt(1, userId);

            ResultSet rs = checkPs.executeQuery();

            if (rs.next()) {
                // UPDATE
                String updateSql = "UPDATE address SET street=?, city=?, state=?, zipcode=? WHERE user_id=?";
                PreparedStatement ps = con.prepareStatement(updateSql);

                ps.setString(1, street);
                ps.setString(2, city);
                ps.setString(3, state);
                ps.setString(4, zipcode);
                ps.setInt(5, userId);

                ps.executeUpdate();

                System.out.println("Address UPDATED for user: " + userId);

            } else {
                //INSERT
                String insertSql = "INSERT INTO address(user_id, street, city, state, country, zipcode) VALUES (?,?,?,?,?,?)";
                PreparedStatement ps = con.prepareStatement(insertSql);

                ps.setInt(1, userId);
                ps.setString(2, street);
                ps.setString(3, city);
                ps.setString(4, state);
                ps.setString(5, "India");
                ps.setString(6, zipcode);

                ps.executeUpdate();

                System.out.println("Address INSERTED for user: " + userId);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}