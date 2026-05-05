<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<%@ page import="java.util.*" %>
<%@ page import="com.ecom.DAO.OrderDAO" %>
<%@ page import="com.ecom.model.User" %>

<link rel="stylesheet" href="<%= request.getContextPath() %>/css/styles.css">

<%
User user = (User) session.getAttribute("user");

if(user == null || !"ADMIN".equals(user.getRole())){
    response.sendRedirect("../login.jsp");
    return;
}

OrderDAO dao = new OrderDAO();
List<Map<String, Object>> orders = dao.getAllOrders();
%>

<!-- ✅ NAVBAR -->
<div class="navbar">
    <div><b>🛠 Admin Panel</b></div>
    <div>
        <a href="dashboard.jsp">Dashboard</a>
        <a href="manage-users.jsp">Users</a>
        <a href="orders.jsp">Orders</a>
        <a href="<%= request.getContextPath() %>/logout">Logout</a>
    </div>
</div>

<div class="container">

<h2 class="page-title">📦 All Orders</h2>

<table class="styled-table">

<tr>
    <th>Order ID</th>
    <th>User ID</th>
    <th>Total</th>
    <th>Status</th>
    <th>Update</th>
</tr>

<%
for(Map<String, Object> o : orders){

    String status = (String) o.get("status");
%>
<tr>
    <td><%= o.get("orderId") %></td>
    <td><%= o.get("userId") %></td>

    <!-- ✅ FIX ₹ -->
    <td>₹ <%= o.get("total") %></td>

    <!-- ✅ STATUS COLOR -->
    <td>
        <span class="status 
            <%= status.equals("PLACED") ? "placed" :
                status.equals("SHIPPED") ? "shipped" :
                status.equals("DELIVERED") ? "delivered" : "" %>">
            <%= status %>
        </span>
    </td>

    <td>
        <form action="<%= request.getContextPath() %>/updateStatus" method="post">

            <input type="hidden" name="orderId" value="<%= o.get("orderId") %>">

            <!-- ✅ Auto select current status -->
            <select name="status">
                <option value="PLACED" <%= status.equals("PLACED") ? "selected" : "" %>>PLACED</option>
                <option value="SHIPPED" <%= status.equals("SHIPPED") ? "selected" : "" %>>SHIPPED</option>
                <option value="DELIVERED" <%= status.equals("DELIVERED") ? "selected" : "" %>>DELIVERED</option>
            </select>

            <button class="update-btn">Update</button>

        </form>
    </td>
</tr>
<%
}
%>

</table>

</div>