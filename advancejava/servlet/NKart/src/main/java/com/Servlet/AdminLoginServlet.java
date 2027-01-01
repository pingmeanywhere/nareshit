package com.Servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.Bean.AdminBean;
import com.DAO.AdminLoginDAO;

@WebServlet("/loginadmin")
public class AdminLoginServlet extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		String uname = req.getParameter("uname");
		String pword = req.getParameter("pword");

		AdminBean admin = new AdminLoginDAO().loginAdmin(uname, pword);

		System.out.println(uname + " : " + pword);

		if (admin == null) {
			throw new RuntimeException("Invalid credentials");
		}

		HttpSession session = req.getSession();
		session.setAttribute("admin", admin);
		req.getRequestDispatcher("admindashboard.jsp").forward(req, res);

	}
}
