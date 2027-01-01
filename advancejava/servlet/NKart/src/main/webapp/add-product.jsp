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

		<%
		String msg = (String) request.getAttribute("msg");
		AdminBean admin = (AdminBean) session.getAttribute("admin");

		out.println("Welcome , " + admin.getFname() + " <br>");
		out.println(msg);
		%>

	</div>

	<jsp:include page="add-product.html"></jsp:include>

</body>
</html>