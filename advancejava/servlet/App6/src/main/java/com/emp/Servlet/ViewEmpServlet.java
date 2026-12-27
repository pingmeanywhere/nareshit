package com.emp.Servlet;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.emp.Bean.EmpBean;
import com.emp.DAO.ViewEmpDAO;

@WebServlet("/view")
public class ViewEmpServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		ArrayList<EmpBean> list = new ViewEmpDAO().retrieveEmpData();

		req.setAttribute("list", list);

		req.getRequestDispatcher("ViewEmployee.jsp").forward(req, res);

	}

}
