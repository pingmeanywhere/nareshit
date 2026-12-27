package com.product.Servlet;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.product.Bean.ProductBean;
import com.product.DAO.GetProductsDAO;

@WebServlet("/view")
public class GetProductServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		ArrayList<ProductBean> list = new GetProductsDAO().getProducts();

		req.setAttribute("list", list);
		req.getRequestDispatcher("view-product.jsp").forward(req, res);

	}

}
