package com.ecom;

import java.io.IOException;
import com.ecom.DAO.ProductDAO;
import com.ecom.model.Product;
import com.ecom.model.User;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/addProduct")
public class AddProductServlet extends HttpServlet {


protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    String name = request.getParameter("name");
    String description = request.getParameter("description");
    double price = Double.parseDouble(request.getParameter("price"));
    int stock = Integer.parseInt(request.getParameter("stock"));
    String imageUrl = request.getParameter("imageUrl");
    int categoryId = Integer.parseInt(request.getParameter("categoryId"));
    
    //Get user form session
    HttpSession session = request.getSession();
    User user = (User) request.getSession().getAttribute("user");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }
    int vendorId = user.getUserId();
    
    //Product product = new Product(name, description, price, stock, imageUrl, vendorId, categoryId,quantity);
    Product product = new Product();
    product.setName(name);
    product.setDescription(description);
    product.setPrice(price);
    product.setStock(stock);
    product.setImageUrl(imageUrl);
    product.setVendorId(vendorId);
    product.setCategoryId(categoryId);
    product.setQuantity(0);
    
    ProductDAO dao = new ProductDAO();
    boolean status = dao.addProduct(product);

    if (status) {
       // response.sendRedirect("vendor/dashboard.jsp");
    	response.sendRedirect(request.getContextPath() + "/vendor/dashboard.jsp");
    } else {
        response.getWriter().println("Failed to add product");
    }
}

}
