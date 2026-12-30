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
import com.user.DAO.UpdateProfileDAO;

@WebServlet("/update")
public class UpdateProfileServlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		String fname = null;
		Cookie[] cookies = req.getCookies();

		if (cookies.length == 0) {
			req.setAttribute("msg", "Invalid Login Credentials");
			req.getRequestDispatcher("register.jsp").forward(req, res);
		} else {
			ServletContext context = req.getServletContext();

			UserBean ub = (UserBean) context.getAttribute("userBean");
			ub.setFristname(req.getParameter("firstname"));
			ub.setLastname(req.getParameter("lastname"));
			ub.setMailid(req.getParameter("mailid"));
			ub.setPhoneno(req.getParameter("phoneno"));

			int rowCount = new UpdateProfileDAO().updateUser(ub);

			if (rowCount > 0) {
				req.setAttribute("msg", "Profile updated successfully");
			} else {
				req.setAttribute("msg", "Failed to update profile data");
			}

			for (Cookie c : cookies) {
				if (c.getName().equals("userCookie")) {
					fname = c.getValue();
				}
			}

			req.setAttribute("fname", fname);
			req.getRequestDispatcher("updateprofile.jsp").forward(req, res);

		}

	}
}
