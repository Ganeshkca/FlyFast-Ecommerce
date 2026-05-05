<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.ecom.model.User" %>
<%@ page import="com.ecom.model.Address" %>
<%@ page import="com.ecom.DAO.AddressDAO" %>
<link rel="stylesheet"
	href="<%=request.getContextPath()%>/css/styles.css">
<%


User user = (User) session.getAttribute("user");

if(user == null){
    response.sendRedirect("../login.jsp");
    return;
}

AddressDAO dao = new AddressDAO();
Address address = dao.getAddressByUserId(user.getUserId());
%>

<h2>Edit Profile</h2>

<form action="<%= request.getContextPath() %>/updateProfile" method="post">

    Name:<br>
    <input type="text" name="name" value="<%= user.getFirstName() %>" required><br><br>

    Phone:<br>
    <input type="text" name="phone" value="<%= user.getPhone() %>"><br><br>

    Address:<br>
    <input type="text" name="address" value="<%= address != null ? address.getStreet() : "" %>"><br><br>

    City:<br>
    <input type="text" name="city" value="<%= address != null ? address.getCity() : "" %>"><br><br>

    State:<br>
    <input type="text" name="state" value="<%= address != null ? address.getState() : "" %>"><br><br>

    Pincode:<br>
    <input type="text" name="pincode" value="<%= address != null ? address.getZipcode() : "" %>"><br><br>

    <button type="submit">Update Profile</button>

</form>

<br>

<a href="profile.jsp">
    <button>⬅ Back</button>
</a>