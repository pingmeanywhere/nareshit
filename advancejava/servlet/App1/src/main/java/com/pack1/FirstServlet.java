package com.pack1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/fs")
public class FirstServlet extends GenericServlet{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		String username = req.getParameter("username");
		String email = req.getParameter("email");
		
		PrintWriter pw = res.getWriter();
		
		res.setContentType("text/html");
		
		
		System.out.println("USER NAME : " + username);
		System.out.println("USER EMAIL : " + email);
		
		pw.println("<div> <h1> <i>User Data<i> </h1><br>");
		pw.println("<b>User Name : " + username + "</b> <br>");
		pw.println("<b>User Email : " + email + "</b> <br> </div>");
		
	
		
	}
	
	

}
