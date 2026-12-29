package com.user.Servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/view")
public class ViewProfileServlet extends HttpServlet {
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		Cookie [] cookies = req.getCookies();
		
		String fname = null;
		
		if(cookies.length == 0) {
			req.setAttribute("msg", "User session expired");
			req.getRequestDispatcher("register.jsp").forward(req, res);
		} else {
			for(Cookie c : cookies) {
				if(c.getName().equals("userCookie")) {
					fname = c.getValue();
				}
			}
		}
		
		req.setAttribute("fname", fname);
		req.getRequestDispatcher("viewprofile.jsp").forward(req, res);
	}
	
}
