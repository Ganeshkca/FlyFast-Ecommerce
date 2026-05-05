<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<link rel="stylesheet" href="<%= request.getContextPath() %>/css/styles.css">

<%@ page import="java.util.List" %>
<%@ page import="com.ecom.DAO.ProductDAO" %>
<%@ page import="com.ecom.model.Product" %>

<%
ProductDAO dao = new ProductDAO();
List<Product> products = dao.getAllProducts();
%>

<!-- NAVBAR -->
<div class="navbar">
    <div><b>🛒 E-Commerce</b></div>
    <div>
        <a href="<%= request.getContextPath() %>/index.jsp">Home</a>
        <a href="<%= request.getContextPath() %>/login.jsp">Login</a>
        <a href="<%= request.getContextPath() %>/register.jsp">Register</a>
    </div>
</div>

 

<div class="register-container">

    <div class="register-form">
        <h2>🛒 Welcome to E-Commerce</h2>

        <a href="login.jsp">
            <button>Login</button>
        </a>

        <br><br>

        <a href="register.jsp">
            <button>Register as Customer</button>
        </a>

        <br><br>

        <a href="signup.jsp?role=VENDOR">
            <button>Register as Vendor</button>
        </a>

        <br><br>

        <a href="login.jsp?role=ADMIN">
            <button>Admin Login</button>
        </a>

    </div>

</div>

<div class="container">

<h2 class="page-title">🛍️ Explore Products</h2>

<div class="product-container">

<%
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

    <a href="<%= request.getContextPath() %>/login.jsp">
        <button class="add-btn">Login to Buy</button>
    </a>

</div>

<%
}
%>

</div>

</div>