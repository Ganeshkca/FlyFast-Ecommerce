package com.ecom.DAO;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.ecom.model.User;
import com.ecom.util.DBConnection;

public class UserDAO {

public boolean registerUser(User user) {

    boolean status = false;

    try {
        Connection con = DBConnection.getConnection();

        String query = "INSERT INTO users(first_name, last_name, email, password, phone, role) VALUES (?, ?, ?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setString(1, user.getFirstName());
        ps.setString(2, user.getLastName());
        ps.setString(3, user.getEmail());
        ps.setString(4, user.getPassword());
        ps.setString(5, user.getPhone());
        ps.setString(6, user.getRole());

        int row = ps.executeUpdate();

        if (row > 0) {
            status = true;
        }
        

    } catch (Exception e) {
        e.printStackTrace();
    }

    return status;
}

public boolean isEmailExists(String email) {
	boolean exists = false;

	try {
		Connection con = DBConnection.getConnection();

		String query = "SELECT * FROM users WHERE email = ?";

		PreparedStatement ps = con.prepareStatement(query);
		ps.setString(1, email);

		exists = ps.executeQuery().next();

	} catch (Exception e) {
		e.printStackTrace();
	}

	return exists;
}

//Login method
public User login(String email,String password)
{
	User user=null;
	try
	{
		Connection con=DBConnection.getConnection();
		String query="SELECT * FROM users WHERE email=? AND password=?";
	  PreparedStatement	ps=con.prepareStatement(query);
	  ps.setString(1, email);
	  ps.setString(2, password);
	  
	  ResultSet rs=ps.executeQuery();
	  if(rs.next())
	  {
		  user=new User();
		  user.setUserId(rs.getInt("user_id"));
		  user.setFirstName(rs.getString("first_name"));
		  user.setEmail(rs.getString("email"));
		  user.setRole(rs.getString("role"));
	  }
	}
	catch(Exception e)
	{
		e.printStackTrace();
	}
	return user;
}
public boolean register(User user) {

    boolean status = false;

    try {
        Connection con = DBConnection.getConnection();

        String sql = "INSERT INTO users(name, email, password, phone, role) VALUES (?,?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, user.getFirstName());
        ps.setString(2, user.getEmail());
        ps.setString(3, user.getPassword());
        ps.setString(4, user.getPhone());
        ps.setString(5, user.getRole());

        ps.executeUpdate();
        status = true;

    } catch (Exception e) {
        e.printStackTrace();
    }

    return status;
}
public int registerAndGetId(User user) {

    int userId = 0;

    try {
        Connection con = DBConnection.getConnection();

        // ✅ FIXED QUERY
        String sql = "INSERT INTO users(first_name, last_name, email, password, phone, role) VALUES (?,?,?,?,?,?)";

        PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

        ps.setString(1, user.getFirstName());
        ps.setString(2, user.getLastName()); // can be null
        ps.setString(3, user.getEmail());
        ps.setString(4, user.getPassword());
        ps.setString(5, user.getPhone());
        ps.setString(6, user.getRole());

        ps.executeUpdate();

        ResultSet rs = ps.getGeneratedKeys();
        if (rs.next()) {
            userId = rs.getInt(1);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return userId;
}
public void updateUser(int userId, String name, String phone) {

    try {
        Connection con = DBConnection.getConnection();

        String sql = "UPDATE users SET first_name=?, phone=? WHERE user_id=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, name);
        ps.setString(2, phone);
        ps.setInt(3, userId);

        ps.executeUpdate();

    } catch (Exception e) {
        e.printStackTrace();
    }
}
public List<User> getAllUsers() {

    List<User> list = new ArrayList<>();

    try {
        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM users";
        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            User u = new User();

            u.setUserId(rs.getInt("user_id"));
            u.setFirstName(rs.getString("first_name"));
            u.setLastName(rs.getString("last_name"));
            u.setEmail(rs.getString("email"));
            u.setRole(rs.getString("role"));

            list.add(u);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}

}
