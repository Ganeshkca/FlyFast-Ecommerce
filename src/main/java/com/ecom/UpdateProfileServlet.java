package com.ecom;

import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.ecom.DAO.AddressDAO;
import com.ecom.DAO.UserDAO;
import com.ecom.model.User;

@WebServlet("/updateProfile")
public class UpdateProfileServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if(user == null){
            response.sendRedirect("login.jsp");
            return;
        }

        int userId = user.getUserId();

        String name = request.getParameter("name");
        String phone = request.getParameter("phone");

        String address = request.getParameter("address");
        String city = request.getParameter("city");
        String state = request.getParameter("state");
        String pincode = request.getParameter("pincode");

        // 🔹 Update user
        UserDAO userDAO = new UserDAO();
        userDAO.updateUser(userId, name, phone);

        // 🔹 Update address
        AddressDAO addressDAO = new AddressDAO();
        addressDAO.updateAddress(userId, address, city, state, pincode);

        // 🔹 Update session
        user.setFirstName(name);
        user.setPhone(phone);

        response.sendRedirect("customer/profile.jsp");
    }
}