<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<title>Vendor Signup</title>

<link rel="stylesheet" href="<%= request.getContextPath() %>/css/styles.css">

</head>
<body>

<div class="register-container">

<form action="<%= request.getContextPath() %>/signup" method="post" class="register-form">

    <h2>Register as Vendor</h2>

    <input type="text" name="firstName" placeholder="First Name" required>

    <input type="text" name="lastName" placeholder="Last Name">

    <input type="email" name="email" placeholder="Email" required
        oninvalid="this.setCustomValidity('Enter a valid email')"
        oninput="this.setCustomValidity('')">

    <input type="password" name="password" placeholder="Password" required
        oninvalid="this.setCustomValidity('Password is required')"
        oninput="this.setCustomValidity('')">

    <input type="text" name="phone" placeholder="Phone Number">

    <!-- 🔒 Fixed role -->
    <input type="hidden" name="role" value="VENDOR">

    <button type="submit">Register</button>

    <p>Already have account? <a href="login.jsp">Login</a></p>

</form>

</div>

</body>
</html>