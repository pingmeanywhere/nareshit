<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<%
	String prodname = request.getParameter("prodname");
	String prodid = request.getParameter("prodid");
	int price = Integer.parseInt(request.getParameter("price"));
	int quantity = Integer.parseInt(request.getParameter("quantity"));

	out.write("<h1> Product Information </h1>");

	out.write("<p> Product Name : " + prodname + "</p>");
	out.write("<p> Product ID : " + prodid + "</p>");
	out.write("<p> Product Price : " + price + "</p>");
	out.write("<p> Product Quantity : " + quantity + "</p>");
	%>

</body>
</html>