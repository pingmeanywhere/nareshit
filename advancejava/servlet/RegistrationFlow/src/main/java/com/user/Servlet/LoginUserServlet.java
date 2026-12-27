package com.user.Servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.user.Bean.UserBean;
import com.user.DAO.GetUserDAO;

@WebServlet("/login")
public class LoginUserServlet extends HttpServlet {
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		String email = req.getParameter("email");
		String password = req.getParameter("password");

		GetUserDAO gudao = new GetUserDAO();
		
		UserBean ub = gudao.getUser(email);

		if (ub == null) {
			throw new RuntimeException("User Not Found with this email");
		}

		req.setAttribute("user", ub);
		req.setAttribute("password", password);
		req.getRequestDispatcher("Dashboard.jsp").forward(req, res);
	}
}
