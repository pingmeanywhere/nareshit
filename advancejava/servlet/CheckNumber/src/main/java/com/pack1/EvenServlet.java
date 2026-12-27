package com.pack1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/es")
public class EvenServlet extends GenericServlet {

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		int number = Integer.parseInt(req.getParameter("number"));

		String result = "Even";

		if(number % 2 != 0) {
			result = "Odd";
		}
		
		System.out.println("RESULT : " + result);

		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");

		pw.write("<h1> NUMBER IS : " + result + "</h1>");
		
		req.getRequestDispatcher("index.html").include(req, res);
		
	}

}
