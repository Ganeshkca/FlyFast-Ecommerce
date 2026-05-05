package com.ecom;

import java.io.IOException;
import com.ecom.DAO.UserDAO;
import com.ecom.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/signup")
public class SignupServlet extends HttpServlet {

protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException 
{
    String firstName = request.getParameter("firstName");
    String lastName  = request.getParameter("lastName");
    String email     = request.getParameter("email");
    String password  = request.getParameter("password");
    String phone     = request.getParameter("phone");
    String role      = request.getParameter("role");

    
 // First name
    if (firstName == null || firstName.trim().isEmpty()) {
        response.getWriter().println("First name can't be empty!");
        return;
    }

    // Email
    if (email == null || email.trim().isEmpty()) {
        response.getWriter().println("Email can't be empty!");
        return;
    }

    // Email format
    if (!email.contains("@")) {
        response.getWriter().println("Invalid email format!");
        return;
    }

    // Password
    if (password == null || password.trim().isEmpty()) {
        response.getWriter().println("Password can't be empty!");
        return;
    }
    
    //  3. Check duplicate
    UserDAO dao = new UserDAO();
    if (dao.isEmailExists(email)) {
        response.getWriter().println("Email already exists!");
        return;
    }

    //  4. Insert user
    User user = new User(firstName, lastName, email, password, phone, role);
    boolean status = dao.registerUser(user);

    if (status) {
    	response.sendRedirect("login.jsp?msg=registered");
    } else {
        response.getWriter().println("Registration Failed!");
    }
}


}
