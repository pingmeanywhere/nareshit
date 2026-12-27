package com.user.Servlet;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.user.Bean.UserBean;
import com.user.DAO.InsertUserDAO;

@WebServlet("/register")
public class InsertUserServlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		UserBean ub = new UserBean();
		ub.setName(req.getParameter("name"));
		ub.setEmail(req.getParameter("email"));
		ub.setPassword(req.getParameter("password"));

		InsertUserDAO iud = new InsertUserDAO();
		int rowCount = iud.insertUser(ub);

		if (rowCount == 0) {
			throw new RuntimeException("User data not inserted into the table");
		}

		System.out.println("User Data Inserted into the table successfully");
		
		req.setAttribute("user", ub);
		req.getRequestDispatcher("Display.jsp").forward(req, res);
		
	}

}
