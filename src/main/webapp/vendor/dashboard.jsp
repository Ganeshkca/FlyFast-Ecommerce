<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.ecom.model.User" %>

<%
User u = (User) session.getAttribute("user");

if(u == null || !"VENDOR".equals(u.getRole())){
    response.sendRedirect("../login.jsp");
    return;
}
%>

<link rel="stylesheet" href="<%= request.getContextPath() %>/css/styles.css">

<div class="navbar">
    <div><b>🛒 Vendor Panel</b></div>
    <div>
        <a href="dashboard.jsp">Dashboard</a>
        <a href="add-product.jsp">Add Product</a>
        <a href="my-products.jsp">My Products</a>
        <a href="<%= request.getContextPath() %>/logout">Logout</a>
    </div>
</div>

<div class="container">
      <h2 class="page-title">👋 Welcome Vendor</h2>

   <a href="add-product.jsp">
        <button class="add-btn">+ Add New Product</button>
    </a>
</div>