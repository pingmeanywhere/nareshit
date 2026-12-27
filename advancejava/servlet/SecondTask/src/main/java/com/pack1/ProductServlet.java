package com.pack1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/product")
public class ProductServlet  extends GenericServlet{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		String prodname = req.getParameter("prodname");
		String prodid = req.getParameter("prodid");
		int prodquantity = Integer.parseInt(req.getParameter("prodquantity"));
		double prodprice= Double.parseDouble(req.getParameter("prodprice"));
		
		System.out.println(prodname + prodid + prodquantity + prodprice);
		
		
		if(prodquantity <= 5) {
			prodprice = prodprice + (prodprice * 0.1);
		}
		
		double totalPrice = prodprice * prodquantity;
		
		
		PrintWriter pw = res.getWriter();
		
		res.setContentType("text/html");
				
		
		pw.write("<h1> Product Details </h1> ");
		pw.write("<p> Product Name :  " + prodname + " </p> ");
		pw.write("<p> Product Id :  " + prodid + " </p> ");
		pw.write("<p> Product Quantity :  " + prodquantity+ " </p> ");
		pw.write("<p> Product Price :  " + prodprice + " </p> ");
		pw.write("<p> Total Price :  " + totalPrice + " </p> ");
		
		
	}

}
