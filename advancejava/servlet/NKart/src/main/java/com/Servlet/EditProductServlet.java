package com.Servlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.Bean.AdminBean;
import com.Bean.ProductBean;

@WebServlet("/edit-product")
public class EditProductServlet extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		HttpSession session = req.getSession(false);

		if (session == null) {
			req.getRequestDispatcher("admin-login.html").forward(req, res);
		} else {
			int pcode = Integer.parseInt(req.getParameter("pcode"));
			AdminBean admin = (AdminBean) session.getAttribute("admin");

			ArrayList<ProductBean> products = (ArrayList<ProductBean>) session.getAttribute("products");

			ProductBean pb = null;

			Iterator<ProductBean> itr = products.listIterator();

			while (itr.hasNext()) {
				ProductBean current = itr.next();

				if (current.getPcode() == pcode) {
					pb = current;
					break;
				}
			}
			
			req.setAttribute("pb", pb);
			req.getRequestDispatcher("edit-product.jsp").forward(req, res);

		}

	}
}
