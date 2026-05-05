<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<link rel="stylesheet" href="<%= request.getContextPath() %>/css/styles.css">

<!-- NAVBAR -->
<div class="navbar">
    <div><b>🛒 E-Commerce</b></div>
    <div>
        <a href="<%= request.getContextPath() %>/index.jsp">Home</a>
        <a href="about.jsp">About</a>
        <a href="contact.jsp">Contact</a>
    </div>
</div>

<div class="container">

    <h2 class="page-title">📘 About Us</h2>

    <div class="about-card">

        <h3>Welcome to Our E-Commerce Platform 🚀</h3>

        <p>
            This project is a full-featured E-Commerce web application built using 
            Java, JSP, Servlets, and MySQL.
        </p>

        <p>
            It allows customers to browse products, add to cart, and place orders.
            Vendors can add and manage products, while Admins control users and orders.
        </p>

        <h3>💡 Features</h3>
        <ul>
            <li>🛍️ Product browsing & search</li>
            <li>🛒 Cart & Order management</li>
            <li>👤 User profile & address</li>
            <li>🛠 Admin dashboard</li>
            <li>📦 Vendor product management</li>
        </ul>

        <h3>🎯 Goal</h3>
        <p>
            To simulate a real-world online shopping platform with role-based access
            (Customer, Vendor, Admin).
        </p>

    </div>

</div>