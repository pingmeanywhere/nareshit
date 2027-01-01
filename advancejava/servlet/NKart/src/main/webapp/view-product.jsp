<%@page import="java.util.Iterator"%>
<%@page import="com.Bean.AdminBean"%>
<%@page import="com.Bean.ProductBean"%>
<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>


	<div>
		<%
		ArrayList<ProductBean> products = (ArrayList<ProductBean>) session.getAttribute("products");
		AdminBean admin = (AdminBean) session.getAttribute("admin");

		if (products.size() == 0) {
			out.println("<div> Products not found </div>");
		} else {

			out.println("<h1> Welcome, " + admin.getFname() + " here are your products </h1>");

			Iterator<ProductBean> itr = products.listIterator();

			while (itr.hasNext()) {
				ProductBean p = itr.next();
				out.println("<div>");
				out.println(
				p.getPcode() + " " + p.getPname() + " " + p.getPcompany() + " " + p.getPprice() + " " + p.getPqty());
				out.println("<a href=\"edit-product?pcode=" + p.getPcode() + "\"> Edit Product </a>");
				out.println("<a href=\"delete-product?pcode=" + p.getPcode() + "\"> Delete Product </a>");
				out.println("</div>");
			}
		}
		%>
	</div>

</body>
</html>