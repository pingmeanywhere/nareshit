package com.user.Servlet;

import java.io.IOException;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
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
		
		
		if(user == null) {
			req.setAttribute("msg", "Invalid Login Credentials");
			req.getRequestDispatcher("register.jsp").forward(req, res);
		}else {
			ServletContext context = req.getServletContext();
			context.setAttribute("userBean", user);
			Cookie cookie = new Cookie("userCookie", user.getFristname());
			res.addCookie(cookie);
			req.getRequestDispatcher("home.jsp").forward(req, res);
		}

	}
}
