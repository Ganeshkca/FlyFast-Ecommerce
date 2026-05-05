<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.ecom.DAO.UserDAO" %>
<%@ page import="com.ecom.model.User" %>

<link rel="stylesheet" href="<%= request.getContextPath() %>/css/styles.css">

<%
User admin = (User) session.getAttribute("user");

if (admin == null || !"ADMIN".equals(admin.getRole())) {
    response.sendRedirect(request.getContextPath() + "/login.jsp");
    return;
}

UserDAO dao = new UserDAO();
List<User> users = dao.getAllUsers();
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

<div class="container">

    <h2 class="page-title">👥 Manage Users</h2>

    <table class="styled-table">

        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>Role</th>
            <th>Action</th>
        </tr>

        <%
        for(User u : users){
        %>
        <tr>
            <td><%= u.getUserId() %></td>
            <td><%= u.getFirstName() %></td>
            <td><%= u.getEmail() %></td>
            <td><%= u.getFirstName() + " " + u.getLastName() %></td>

            <!-- ROLE WITH COLOR -->
            <td>
                <span class="status 
                    <%= u.getRole().equals("ADMIN") ? "delivered" :
                        u.getRole().equals("VENDOR") ? "shipped" : "placed" %>">
                    <%= u.getRole() %>
                </span>
            </td>

            <!-- DELETE BUTTON -->
            <td>
                <form action="<%= request.getContextPath() %>/deleteUser" method="post">
                    <input type="hidden" name="userId" value="<%= u.getUserId() %>">
                    <button class="delete-btn">Delete</button>
                </form>
            </td>
        </tr>
        <%
        }
        %>
 
    </table>

</div>