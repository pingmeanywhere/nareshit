package com.pack1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/user")
public class UserServlet extends GenericServlet{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		
		String name = req.getParameter("name");
		String password = req.getParameter("password");
		
		
		PrintWriter pw = res.getWriter();
		
		res.setContentType("text/html");
		
		System.out.println(name + " "  + password);
		
		
		
		if(name.equals("Your Name") && password.equals("java is awesome") ) {			
			pw.write("<h1> Welcome, " + name + " </h1> ");
			pw.write("<p> You did the task </p> ");
		} else {			
			pw.write("<h1> Welcome, " + name + " </h1> ");
			pw.write("<p> Invalid Credenatinals </p> ");
		}
		
	}

}
