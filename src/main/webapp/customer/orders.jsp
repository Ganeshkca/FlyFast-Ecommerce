<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*"%>
<%@ page import="com.ecom.DAO.OrderDAO"%>
<%@ page import="com.ecom.model.User"%>
<%@ page import="com.ecom.model.Product"%>

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/css/styles.css">

<%
User user = (User) session.getAttribute("user");

if (user == null) {
	response.sendRedirect(request.getContextPath() + "/login.jsp");
	return;
}

OrderDAO dao = new OrderDAO();
List<String> orders = dao.getOrdersByUser(user.getUserId());
%>

<h2 class="page-title">Your Orders</h2>

<%-- Success Message --%>
<%
if ("true".equals(request.getParameter("success"))) {
%>
<div class="success-msg">✅ Order placed successfully!</div>
<%
}
%>

<%
if (orders.isEmpty()) {
%>
<p class="empty-msg">No orders found</p>
<%
} else {

for (String o : orders) {

	String[] data = o.split("\\|");
	int orderId = Integer.parseInt(data[0]);

	List<Product> items = dao.getOrderItems(orderId);
	String status = data[2];
%>

<div class="order-card">

	<h3>Order ID: <%=data[0]%></h3>
		 
	<div class="tracking">

    <!-- PLACED -->
    <div class="step <%= "PLACED".equals(status) || "SHIPPED".equals(status) || "DELIVERED".equals(status) ? "active" : "" %>">
        <div class="circle"></div>
        <div class="label">Placed</div>
    </div>

    <!-- SHIPPED -->
    <div class="step <%= "SHIPPED".equals(status) || "DELIVERED".equals(status) ? "active" : "" %>">
        <div class="circle"></div>
        <div class="label">Shipped</div>
    </div>

    <!-- DELIVERED -->
    <div class="step <%= "DELIVERED".equals(status) ? "active" : "" %>">
        <div class="circle"></div>
        <div class="label">Delivered</div>
    </div>

</div> 

	

	<p>
		<b>Date:</b>
		<%=data[3]%></p>

	<%-- Cancel Button --%>
	<%
	if (status.equals("PLACED")) {
	%>
	<form action="<%=request.getContextPath()%>/cancelOrder"
		method="post">
		<input type="hidden" name="orderId" value="<%=data[0]%>">
		<button class="cancel-btn">Cancel Order</button>
	</form>
	<%
	}
	%>

	<%-- Order Items --%>
	<table class="order-table">
		<tr>
			<th>Image</th>
			<th>Product</th>
			<th>Quantity</th>
			<th>Price</th>
		</tr>

		<%
		for (Product p : items) {
		%>
		<tr>
			<td><img src="<%=p.getImageUrl()%>" width="60" height="60">
			</td>
			<td><%=p.getName()%></td>
			<td><%=p.getQuantity()%></td>
			<td>₹ <%=p.getPrice()%></td>
		</tr>
		<%
		}
		%>
	</table>

	<p class="total">
		Total: ₹
		<%=data[1]%></p>

</div>

<%
}
}
%>

<br>

<a href="<%=request.getContextPath()%>/customer/home.jsp">
	<button class="back-btn">⬅ Continue Shopping</button>
</a>