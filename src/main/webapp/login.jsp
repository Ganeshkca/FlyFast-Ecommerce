<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<html>
<head>
    <title>Login</title>

    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/styles.css">
</head>
<body>

<div class="register-container">

    <form action="<%= request.getContextPath() %>/login" method="post" class="register-form">

        <h2>Login</h2>

        <!-- ✅ Success Message -->
        <%
        String msg = request.getParameter("msg");
        if("registered".equals(msg)){
        %>
        <p style="color:green;">✅ Registration successful! Please login.</p>
        <%
        }
        %>

        <input type="email" name="email" placeholder="Email" required>

        <input type="password" name="password" placeholder="Password" required>

        <button type="submit">Login</button>

        <p>
            Don't have an account? 
            <a href="register.jsp">Register</a>
        </p>

    </form>

</div>

</body>
</html>s