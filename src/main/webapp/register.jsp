<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
    <%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<link rel="stylesheet" href="<%= request.getContextPath() %>/css/styles.css">

<div class="register-container">

    <form action="<%= request.getContextPath() %>/register" method="post" class="register-form">

        <h2>Create Account</h2>

        <input type="text" name="name" placeholder="Full Name" required>

        <input type="email" name="email" placeholder="Email" required>

        <input type="password" name="password" placeholder="Password" required>

        <input type="text" name="phone" placeholder="Phone Number">

        <input type="text" name="address" placeholder="Address">

        <input type="text" name="city" placeholder="City">

        <input type="text" name="state" placeholder="State">

        <input type="text" name="pincode" placeholder="Pincode">
        
        <input type="hidden" name="role" value="CUSTOMER">

        <button type="submit">Register</button>
        
       

        <p>Already have account? <a href="login.jsp">Login</a></p>

    </form>

</div>