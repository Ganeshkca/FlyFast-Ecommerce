package com.ecom;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import com.ecom.DAO.CartDAO;
import com.ecom.DAO.OrderDAO;
import com.ecom.model.Product;
import com.ecom.model.User;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        int userId = user.getUserId();

        CartDAO cartDAO = new CartDAO();
        List<Product> cartItems = cartDAO.getCartItems(userId);
        System.out.println("CHECKOUT SERVLET HIT");
        // Save order
        OrderDAO orderDAO = new OrderDAO();
        //orderDAO.placeOrder(userId, cartItems);
         // Clear cart
        boolean status = orderDAO.placeOrder(userId, cartItems);

        if (status) {
            cartDAO.clearCart(userId);
            response.sendRedirect("customer/orders.jsp?success=true");
        } else {
            response.sendRedirect("customer/cart.jsp?error=order_failed");
        }
      }
}