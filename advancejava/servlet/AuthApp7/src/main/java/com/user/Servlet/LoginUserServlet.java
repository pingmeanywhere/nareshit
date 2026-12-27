package com.user.Servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.user.Bean.UserBean;
import com.user.DAO.LoginUserDAO;

@WebServlet("/login")
public class LoginUserServlet extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		String username = req.getParameter("username");
		String password = req.getParameter("password");

		UserBean user = new LoginUserDAO().getUser(username, password);

		req.setAttribute("user", user);
		req.getRequestDispatcher("dashboard.jsp").forward(req, res);

	}
}
