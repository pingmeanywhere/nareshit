package com.auth;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/register")
public class RegisterServlet extends GenericServlet {

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		// TODO Auto-generated method stub

		String name = req.getParameter("name");
		String age = req.getParameter("age");
		String mobile = req.getParameter("mobile");
		String email = req.getParameter("email");
		String department = req.getParameter("department");
		String salary = req.getParameter("salary");
		String city = req.getParameter("city");
		String designation = req.getParameter("designation");
		String experience = req.getParameter("experience");

		System.out.println("NAME : " + name);
		System.out.println("experience : " + experience);

		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");

		pw.write("""
				    <div
				  style="
				    display: flex;
				    width: 100%;
				    justify-content: center;
				    align-items: center;
				    border: 1px solid gray;
				    padding: 8px;
				    border-radius: 8px;
				    flex-direction: column;
				  "
				>
				  <h1>User Data</h1>""" + 
				  " <p>Name : " + name + "</p>" + 
				 " <p>Age : " + age + "</p> " + 
				 " <p>Mobile " + mobile + "</p> " + 
				 " <p>Email : " + email + "</p> " + 
				 " <p>department : " + department + "</p> " + 
				 " <p>Salary : " + salary + "</p> " + 
				 " <p>City : " + city + "</p> " + 
				 " <p>Designation : " + designation + "</p> " + 
				 " <p>Experience : " + experience + "</p> " + 
				"</div> " 
				);
	}

}
