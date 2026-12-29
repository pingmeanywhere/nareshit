package com.user.Servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.user.Bean.UserBean;
import com.user.DAO.RegisterUserDAO;

@WebServlet("/register")
public class RegisterUserServlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		UserBean user = new UserBean();

		user.setFristname(req.getParameter("firstname"));
		user.setLastname(req.getParameter("lastname"));
		user.setPassword(req.getParameter("password"));
		user.setUsername(req.getParameter("username"));
		user.setMailid(req.getParameter("mailid"));
		user.setPhoneno(req.getParameter("phoneno"));

		int rowCount = new RegisterUserDAO().insertUserData(user);

		System.out.println(user.getFristname() + " - > " + user.getLastname());
		req.setAttribute("msg", "user registered succssfully");
		req.getRequestDispatcher("register.jsp").forward(req, res);

	}
}
