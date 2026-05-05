<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.ecom.model.User" %>
<%@ page import="com.ecom.model.Address" %>
<%@ page import="com.ecom.DAO.AddressDAO" %>

<link rel="stylesheet" href="<%= request.getContextPath() %>/css/styles.css">

<%
User user = (User) session.getAttribute("user");

if(user == null){
    response.sendRedirect("../login.jsp");
    return;
}

AddressDAO dao = new AddressDAO();
Address address = dao.getAddressByUserId(user.getUserId());
%>

<!-- NAVBAR -->
<div class="navbar">
    <div><b>🛒 E-Commerce</b></div>
    <div>
        <a href="home.jsp">Home</a>
        <a href="cart.jsp">Cart</a>
        <a href="orders.jsp">Orders</a>
        <a href="profile.jsp">Profile</a>
        <a href="<%= request.getContextPath() %>/logout">Logout</a>
    </div>
</div>

<div class="container">

    <h2 class="page-title">👤 My Profile</h2>

    <div class="profile-card">

        <!-- USER INFO -->
        <h3>User Info</h3>
        <p><b>Name:</b> <%= user.getFirstName() %></p>
        <p><b>Email:</b> <%= user.getEmail() %></p>

        <hr>

        <!-- ADDRESS -->
        <h3>Address</h3>

        <%
        if(address != null){
        %>
        <p><b>Street:</b> <%= address.getStreet() %></p>
        <p><b>City:</b> <%= address.getCity() %></p>
        <p><b>State:</b> <%= address.getState() %></p>
        <p><b>Country:</b> <%= address.getCountry() %></p>
        <p><b>Pincode:</b> <%= address.getZipcode() %></p>
        <%
        } else {
        %>
        <p>No address found</p>
        <%
        }
        %>

        <br>

        <a href="edit-profile.jsp">
            <button>Edit Profile</button>
        </a>

        <a href="home.jsp">
            <button class="back-btn">&larr; Back to Home</button>
        </a>

    </div>

</div>