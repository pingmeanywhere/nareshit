package com.emp;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/register")
public class EmployeeServlet extends GenericServlet {

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		String empname = req.getParameter("empname");
		String empid = req.getParameter("empid");
		double salary = Double.parseDouble(req.getParameter("salary"));
		int experience = Integer.parseInt(req.getParameter("experience"));
		
		if(experience >= 5) {
			salary = salary + (salary * 0.1);
		}
		
		System.out.println("NAME : " + empname);
		System.out.println("empid : " + empid);
		System.out.println("salary : " + salary);
		System.out.println("experience : " + experience);
		
		
		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");
		
		
		pw.write("<h1> Employee Information</h1>");
		
		pw.write("<div> Name : " + empname + " </div>");
		pw.write("<div> ID : " + empid + " </div>");
		pw.write("<div> Salary : " + salary + " </div>");
		pw.write("<div> Experience : " + experience + " </div>");
		
	}

}
