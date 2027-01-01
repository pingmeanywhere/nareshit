package com.Servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.Bean.ProductBean;
import com.DAO.AddProductDAO;

@WebServlet("/add-product")
public class AddProductServlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		HttpSession session = req.getSession(false);

		if (session == null) {
			req.getRequestDispatcher("adminlogin.html");
		} else {
			ProductBean productBean = new ProductBean();

			productBean.setPcode(Integer.parseInt(req.getParameter("pcode")));
			productBean.setPname(req.getParameter("pname"));
			productBean.setPcompany(req.getParameter("pcompany"));
			productBean.setPprice(Integer.parseInt(req.getParameter("pprice")));
			productBean.setPqty(Integer.parseInt(req.getParameter("pqty")));

			int rowCount = new AddProductDAO().insertProductData(productBean);

			if (rowCount > 0) {
				req.setAttribute("msg", "Product Added Successfully");
			} else {
				req.setAttribute("msg", "Failed to insert the product details");
			}
			req.getRequestDispatcher("add-product.jsp").forward(req, res);
		}

	}

}
