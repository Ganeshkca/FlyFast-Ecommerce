<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.ecom.model.User" %>

<%
User user = (User) session.getAttribute("user");

if(user == null){
    response.sendRedirect("../login.jsp");
    return;
}
%>

<h2>Payment Page</h2>

<form action="<%= request.getContextPath() %>/checkout" method="post">

    <label>Card Number:</label><br>
    <input type="text" name="card" required><br><br>

    <label>Expiry:</label><br>
    <input type="text" name="expiry" required><br><br>

    <label>CVV:</label><br>
    <input type="password" name="cvv" required><br><br>

    <button type="submit">Pay & Place Order</button>

</form>

<br>

<a href="cart.jsp">
    <button>⬅ Back to Cart</button>
</a>