<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="java.util.Map"%>
<%@ page import="com.ecom.DAO.ProductDAO"%>
<%@ page import="com.ecom.DAO.CategoryDAO"%>
<%@ page import="com.ecom.model.Product"%>
<%@ page import="com.ecom.model.User"%>

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/css/styles.css">

<%
User u = (User) session.getAttribute("user");

if (u == null) {
	response.sendRedirect(request.getContextPath() + "/login.jsp");
	return;
}

ProductDAO dao = new ProductDAO();
CategoryDAO cdao = new CategoryDAO();

Map<Integer, String> categories = cdao.getAllCategories();

String keyword = request.getParameter("search");
String categoryIdStr = request.getParameter("categoryId");

List<Product> products;

if (categoryIdStr != null && !categoryIdStr.isEmpty()) {
	int categoryId = Integer.parseInt(categoryIdStr);
	products = dao.getProductsByCategory(categoryId);

} else if (keyword != null && !keyword.trim().isEmpty()) {
	products = dao.searchProducts(keyword);

} else {
	products = dao.getAllProducts();
}

// Category title
String selectedCategoryName = "All Products";
if (categoryIdStr != null && !categoryIdStr.isEmpty()) {
	selectedCategoryName = categories.get(Integer.parseInt(categoryIdStr));
}
%>

<!-- NAVBAR -->
<div class="navbar">

    <div><b>🛒 E-Commerce</b></div>

    <div>

        <!-- 👤 USER NAME -->
        <span style="margin-right:15px;">
            Hi, <%= u.getFirstName() %> 👋
        </span>

        <a href="<%= request.getContextPath() %>/customer/home.jsp">Home</a>
        <a href="<%= request.getContextPath() %>/customer/cart.jsp">Cart</a>
        <a href="<%= request.getContextPath() %>/customer/orders.jsp">Orders</a>
        <a href="<%= request.getContextPath() %>/customer/profile.jsp">Profile</a>
        <a href="<%= request.getContextPath() %>/logout">Logout</a>

        <% if("ADMIN".equals(u.getRole())){ %>
            <a href="<%= request.getContextPath() %>/admin/orders.jsp">Admin</a>
        <% } %>

    </div>

</div>

<!-- FILTER -->
<div class="container">

	<form method="get" action="home.jsp">

		<input type="text" name="search" placeholder="Search products..."
			value="<%=keyword != null ? keyword : ""%>"> <select
			name="categoryId">
			<option value="">All Categories</option>

			<%
			for (Map.Entry<Integer, String> entry : categories.entrySet()) {
			%>
			<option value="<%=entry.getKey()%>"
				<%=entry.getKey().toString().equals(categoryIdStr) ? "selected" : ""%>>
				<%=entry.getValue()%>
			</option>
			<%
			}
			%>

		</select>

		<button type="submit">Apply</button>
	</form>

	<h2 class="page-title">
		🛍️
		<%=selectedCategoryName%></h2>

	<!-- PRODUCTS -->
	<div class="product-container">

		<%
		if (products.isEmpty()) {
		%>
		<p style="color: white; font-size: 18px;">🚫 No products found in
			this category</p>
		<%
		} else {
		for (Product p : products) {
		%>


		<div class="product-card">
			<%
			String img = p.getImageUrl();
			if (img == null || img.isEmpty()) {
				img = "https://via.placeholder.com/150";
			}
			%>

			<img src="<%=img%>">
			<h3><%=p.getName()%></h3>
			<p class="price">
				₹
				<%=p.getPrice()%></p>

			<form action="<%=request.getContextPath()%>/addToCart"
				method="post">
				<input type="hidden" name="productId"
					value="<%=p.getProductId()%>">
				<button class="add-btn">Add to Cart</button>
			</form>
		</div>

		<%
		}
		}
		%>

	</div>

</div>