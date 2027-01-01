package com.Servlet;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.Bean.ProductBean;
import com.DAO.AddProductDAO;
import com.DAO.ViewProductAdminDAO;

@WebServlet("/admin-view")
public class ViewProductAdminServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		HttpSession session = req.getSession(false);

		if (session == null) {
			req.getRequestDispatcher("adminlogin.html");
		} else {

			ArrayList<ProductBean> products = new ViewProductAdminDAO().reteriveProducts();
			session.setAttribute("products", products);
			req.getRequestDispatcher("view-product.jsp").forward(req, res);

			if (products.isEmpty()) {
				System.out.println("NO PRODUCTS FOUND");
			} else {
				System.out.println("PRoduct are : " + products);
			}

		}
	}

}
