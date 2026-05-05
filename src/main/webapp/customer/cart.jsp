<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.ecom.DAO.CartDAO" %>
<%@ page import="com.ecom.model.Product" %>
<%@ page import="com.ecom.model.User" %>

<link rel="stylesheet" href="<%= request.getContextPath() %>/css/styles.css">

<%
User user = (User) session.getAttribute("user");

if(user == null){
    response.sendRedirect(request.getContextPath() + "/login.jsp");
    return;
}

CartDAO dao = new CartDAO();
List<Product> cartItems = dao.getCartItems(user.getUserId());
%>

<h2 class="page-title">Your Cart</h2>

<!-- ✅ Success Message -->
<%
if("true".equals(request.getParameter("success"))){
%>
<div class="success-msg">
    ✅ Order placed successfully!
</div>
<%
}
%>

<%
double total = 0;
%>

<div class="product-container">

<%
for(Product p : cartItems){
    total += p.getPrice() * p.getQuantity();
%>

<div class="product-card">

    <img src="<%= p.getImageUrl() %>">

    <h3><%= p.getName() %></h3>
    <p class="price">₹ <%= p.getPrice() %></p>

    <p>Quantity: <b><%= p.getQuantity() %></b></p>

    <!-- Quantity Controls -->
    <div>
        <form action="<%= request.getContextPath() %>/decreaseCart" method="post" style="display:inline;">
            <input type="hidden" name="productId" value="<%= p.getProductId() %>">
            <button>-</button>
        </form>

        <form action="<%= request.getContextPath() %>/addToCart" method="post" style="display:inline;">
            <input type="hidden" name="productId" value="<%= p.getProductId() %>">
            <button>+</button>
        </form>
    </div>

</div>

<%
}
%>

</div>

<!-- ✅ TOTAL SECTION -->
<div class="cart-summary">
    <h3>Total Amount: ₹ <%= total %></h3>

    <a href="<%= request.getContextPath() %>/customer/home.jsp">
        <button class="back-btn">⬅ Continue Shopping</button>
    </a>

    <form action="<%= request.getContextPath() %>/checkout" method="post" style="display:inline;">
        <button>Proceed to Checkout</button>
    </form>
</div>