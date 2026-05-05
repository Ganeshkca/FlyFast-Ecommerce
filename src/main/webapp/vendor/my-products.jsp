<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.ecom.DAO.ProductDAO" %>
<%@ page import="com.ecom.model.Product" %>
<%@ page import="com.ecom.model.User" %>

<link rel="stylesheet" href="<%= request.getContextPath() %>/css/styles.css">

<%
User u = (User) session.getAttribute("user");

if(u == null || !"VENDOR".equals(u.getRole())){
    response.sendRedirect(request.getContextPath() + "/login.jsp");
    return;
}

ProductDAO dao = new ProductDAO();
List<Product> products = dao.getProductsByVendor(u.getUserId());
%>

<!-- NAVBAR -->
<div class="navbar">
    <div><b>📦 Vendor Panel</b></div>
    <div>
        <a href="dashboard.jsp">Dashboard</a>
        <a href="add-product.jsp">Add Product</a>
        <a href="my-products.jsp">My Products</a>
        <a href="<%= request.getContextPath() %>/logout">Logout</a>
    </div>
</div>

<div class="container">

<h2 class="page-title">📦 My Products</h2>

<div class="product-container">

<%
if(products.isEmpty()){
%>
    <p style="color:white;">🚫 No products added yet</p>
<%
} else {
for(Product p : products){

    String img = p.getImageUrl();
    if(img == null || img.isEmpty()){
        img = "https://via.placeholder.com/150";
    }
%>

<div class="product-card">

    <img src="<%= img %>">

    <h3><%= p.getName() %></h3>
    <p class="price">₹ <%= p.getPrice() %></p>

    <!-- EDIT BUTTON -->
    <a href="edit-product.jsp?id=<%= p.getProductId() %>">
        <button class="add-btn">Edit</button>
    </a>

    <!-- DELETE BUTTON -->
    <form action="<%= request.getContextPath() %>/deleteProduct" method="post" style="display:inline;">
        <input type="hidden" name="productId" value="<%= p.getProductId() %>">
        <button class="delete-btn">Delete</button>
    </form>

</div>

<%
}
}
%>

</div>
</div>