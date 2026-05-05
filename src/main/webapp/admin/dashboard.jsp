<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="com.ecom.model.User" %>

<link rel="stylesheet" href="<%= request.getContextPath() %>/css/styles.css">

<%
User user = (User) session.getAttribute("user");

if (user == null || !"ADMIN".equals(user.getRole())) {
    response.sendRedirect(request.getContextPath() + "/login.jsp");
    return;
}
%>

<!-- NAVBAR -->
<div class="navbar">
    <div><b>🛠 Admin Panel</b></div>
    <div>
        <a href="dashboard.jsp">Dashboard</a>
        <a href="manage-users.jsp">Users</a>
        <a href="orders.jsp">Orders</a>
        <a href="<%= request.getContextPath() %>/logout">Logout</a>
    </div>
</div>

<!-- CONTENT -->
<div class="container">

    <h2 class="page-title">📊 Admin Dashboard</h2>

    <div class="product-container">

        <div class="product-card">
            <h3>👥 Manage Users</h3>
            <a href="manage-users.jsp">
                <button>View Users</button>
            </a>
        </div>

        <div class="product-card">
            <h3>📦 Orders</h3>
            <a href="orders.jsp">
                <button>View Orders</button>
            </a>
        </div>

    </div>

</div>