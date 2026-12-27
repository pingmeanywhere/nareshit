package com.pack1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/fs")
public class Factorialservlet extends GenericServlet {

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		// TODO Auto-generated method stub

		int number = Integer.parseInt(req.getParameter("number"));

		int result = 1;

		while (number != 1) {
			result = result * number;
			number--;
		}
		
		System.out.println("RESULT : " + result);

		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");

		pw.write("<h1> Factorial : " + result + "</h1>");
		
		req.getRequestDispatcher("index.html").include(req, res);

	}

}
