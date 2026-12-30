package com.user.Servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		Cookie[] cookies = req.getCookies();

		if (cookies.length == 0) {
			req.setAttribute("msg", "User session expired");
			req.getRequestDispatcher("register.jsp").forward(req, res);
		} else {
			req.getServletContext().removeAttribute("userBean");
			for (Cookie c : cookies) {
				if (c.getName().equals("userCookie")) {
					c.setMaxAge(0);
					res.addCookie(c);
					req.setAttribute("msg", "User logged out successfully");
					req.getRequestDispatcher("register.jsp").forward(req, res);
				}
			}
		}
	}

}
