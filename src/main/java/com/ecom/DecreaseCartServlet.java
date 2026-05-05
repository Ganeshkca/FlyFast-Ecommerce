package com.ecom;

import java.io.IOException;

import com.ecom.DAO.CartDAO;
import com.ecom.model.User;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/decreaseCart")
public class DecreaseCartServlet extends HttpServlet
{
	protected void doPost(HttpServletRequest request,HttpServletResponse respose) throws IOException
	{
		int productId=Integer.parseInt(request.getParameter("productId"));
		HttpSession session=request.getSession();
		User user=(User) session.getAttribute("user");
		if(user==null)
		{
			respose.sendRedirect("login.jsp");
			return;
		}
	CartDAO	dao=new CartDAO();
	dao.decreaseQuantity(user.getUserId(), productId);
	respose.sendRedirect("customer/cart.jsp");
	}
}
