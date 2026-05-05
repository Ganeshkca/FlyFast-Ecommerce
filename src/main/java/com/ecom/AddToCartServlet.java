package com.ecom;

import java.io.IOException;

import com.ecom.DAO.CartDAO;
import com.ecom.model.User;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/addToCart")
public class AddToCartServlet extends HttpServlet {

	
protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

	
    HttpSession session = request.getSession();
    User user = (User) request.getSession().getAttribute("user");
    
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }
    int productId = Integer.parseInt(request.getParameter("productId"));
    int userId = user.getUserId();

    CartDAO dao = new CartDAO();
    boolean status = dao.addToCart(userId, productId);

    if (status) {
        //response.sendRedirect("customer/home.jsp");
    	response.sendRedirect(request.getContextPath() + "/customer/home.jsp");
    } else {
        response.getWriter().println("Failed to add to cart");
    }
}




}
