package com.ecom;

import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.ecom.DAO.AddressDAO;
import com.ecom.DAO.UserDAO;
import com.ecom.model.User;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String lastname=request.getParameter("last_name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String phone = request.getParameter("phone");
        
        String address = request.getParameter("address");
        String city = request.getParameter("city");
        String state = request.getParameter("state");
        String pincode = request.getParameter("pincode");
        
        User user = new User();
        user.setFirstName(name);
        user.setLastName("");
        user.setEmail(email);
        user.setPassword(password);
        user.setPhone(phone);
        //user.setRole("CUSTOMER"); // default role
        String role = request.getParameter("role");

        if(role == null || role.isEmpty()){
            role = "CUSTOMER";
        }

        user.setRole(role);

        UserDAO dao = new UserDAO();
        int userId = dao.registerAndGetId(user);

        if (userId > 0) {

            // 🔹 Save address
            AddressDAO addressDAO = new AddressDAO();
            addressDAO.saveAddress(userId, address, city, state, "India", pincode);

            response.sendRedirect("login.jsp");

        } else {
            response.getWriter().println("Registration failed");
        }
    }
}