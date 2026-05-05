<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="com.ecom.DAO.CategoryDAO" %>
<%@ page import="java.util.Map" %>
<%@ page import="com.ecom.model.User" %>

<%
// Session check
User u = (User) session.getAttribute("user");

if(u == null || !"VENDOR".equals(u.getRole())){
    response.sendRedirect(request.getContextPath() + "/login.jsp");
    return;
}

// Load categories
CategoryDAO cdao = new CategoryDAO();
Map<Integer, String> categories = cdao.getAllCategories();

%>

<!DOCTYPE html>

<html>
<head>
    <meta charset="UTF-8">
    <title>Add Product</title>
</head>
<body>
<link rel="stylesheet" href="<%= request.getContextPath() %>/css/styles.css">

<div class="navbar">
    <div><b>📦 Vendor Panel</b></div>
    <div>
        <a href="dashboard.jsp">Dashboard</a>
        <a href="add-product.jsp">Add Product</a>
        <a href="<%= request.getContextPath() %>/logout">Logout</a>
    </div>
</div>

<div class="register-container">

    <form action="<%= request.getContextPath() %>/addProduct" method="post" class="register-form">

        <h2>Add Product</h2>

        <input type="text" name="name" placeholder="Product Name" required>

        <input type="text" name="description" placeholder="Description" required>

        <input type="number" name="price" placeholder="Price" step="0.01" required>

        <input type="number" name="stock" placeholder="Stock" required>

        <input type="text" name="imageUrl" placeholder="Image URL">

        <select name="categoryId" required>
            <option value="">Select Category</option>

            <%
            for (Map.Entry<Integer, String> entry : categories.entrySet()) {
            %>
            <option value="<%= entry.getKey() %>">
                <%= entry.getValue() %>
            </option>
            <%
            }
            %>
        </select>

        <button type="submit">Add Product</button>

    </form>

</div>

</body>
</html>
