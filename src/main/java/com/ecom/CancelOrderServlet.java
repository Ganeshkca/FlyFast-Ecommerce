package com.ecom;

import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.ecom.DAO.OrderDAO;

@WebServlet("/cancelOrder")
public class CancelOrderServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		int orderId = Integer.parseInt(request.getParameter("orderId"));

		OrderDAO dao = new OrderDAO();
		dao.cancelOrder(orderId);

		response.sendRedirect("customer/orders.jsp");
	}
}
