package com.product.Servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.product.Bean.ProductBean;
import com.product.DAO.InsertProductDAO;

@WebServlet("/insert-prod")
public class InsertProductServlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		ProductBean pb = new ProductBean();

		pb.setCode(req.getParameter("code"));
		pb.setName(req.getParameter("name"));
		pb.setCompany(req.getParameter("company"));
		pb.setPrice(Integer.parseInt(req.getParameter("price")));
		pb.setQuantity(Integer.parseInt(req.getParameter("quantity")));

		int rowCount = new InsertProductDAO().insertProduct(pb);

		if (rowCount == 0) {
			System.out.println("Failed to insert product record!!!");
		}

		req.setAttribute("rowCount", rowCount);

		req.getRequestDispatcher("insert-product.jsp").forward(req, res);

	}
}
