package com.pack1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/calculate")
public class StudentServlet extends GenericServlet {

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		// TODO Auto-generated method stub

		try {

			String name = req.getParameter("name");

			int marks1 = Integer.parseInt(req.getParameter("subject1"));
			int marks2 = Integer.parseInt(req.getParameter("subject2"));
			int marks3 = Integer.parseInt(req.getParameter("subject3"));

			System.out.println("Name : " + name);
			System.out.println("Marks 1 : " + marks1);
			System.out.println("Marks 2 : " + marks2);
			System.out.println("Marks 3 : " + marks3);

			PrintWriter pw = res.getWriter();
			res.setContentType("text/html");

			if ((marks1 < 0 || marks1 > 100) || (marks2 < 0 || marks2 > 100) || (marks3 < 0 || marks3 > 100)) {
				pw.write("<h1> Invalid Marks</h1>");
				return;
			}

			char grade = 'F';
			double average = (marks1 + marks2 + marks3) / 3;

			if (marks1 > 30 && marks2 > 30 && marks3 > 30) {
				if (average > 90) {
					grade = 'A';
				} else if (average > 75) {
					grade = 'B';
				} else if (average > 60) {
					grade = 'C';
				} else if (average > 45) {
					grade = 'D';
				} else if (average > 30) {
					grade = 'E';
				}
			}

			pw.write("<div style=\"margin: 50 auto; background-color: olivedrab; padding: 20px;\">");
			pw.write("<h1>Student Result</h1>");
			pw.write("<h4>Student Name :  " + name + "</h4>");
			pw.write("<h6>Subject 1 :  " + marks1 + "</h6>");
			pw.write("<h6>Subject 2 :  " + marks2 + "</h6>");
			pw.write("<h6>Subject 3 :  " + marks3 + "</h6>");
			pw.write("<h6>Average :  " + average + "</h6>");
			pw.write("<h6>Grade :  " + grade + "</h6>");
			pw.write("</div>");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
