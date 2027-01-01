<%@page import="com.Bean.AdminBean"%>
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
		<h1>
			<%
			AdminBean admin = (AdminBean) session.getAttribute("admin");

			out.println("Welcome, " + admin.getFname());
			%>
		</h1>
		<a href="add-product.html">Add Product</a> <a href="admin-view">View
			Product</a> <a href="logoutamdin">Logout</a>
	</div>

</body>
</html>