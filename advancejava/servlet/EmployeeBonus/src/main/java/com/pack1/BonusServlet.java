package com.pack1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/bonus")
public class BonusServlet extends GenericServlet {

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		// TODO Auto-generated method stub

		String name = req.getParameter("name");
		String empid = req.getParameter("empid");

		double salary = Double.parseDouble(req.getParameter("salary"));
		int bonusPercentage = Integer.parseInt(req.getParameter("bonus"));

		System.out.println("Name : " + name);
		System.out.println("Id : " + empid);
		System.out.println("Salary : " + salary);
		System.out.println("Bonus : " + bonusPercentage + "%");

		double totalSalary = salary + (salary * bonusPercentage / 100);

		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");
		
		
		pw.write("<div><h1> Employee Information </h1><br>");
		pw.write("<h4> Employee Name : " + name + "</h4>");
		pw.write("<h4> Employee Id : " + empid + "</h4>");
		pw.write("<h4> Employee salary : " + salary + "</h4>");
		pw.write("<h4> Employee bonus : " + bonusPercentage + "</h4>");
		pw.write("<h4> Employee total slary : " + totalSalary + "</h4> </div>");

		req.getRequestDispatcher("index.html").include(req, res);

	}

}
