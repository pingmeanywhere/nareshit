<%@page import="com.user.Bean.UserBean"%>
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
		UserBean ub = (UserBean) application.getAttribute("userBean");
		out.println("Welcome, " + ub.getFristname());
		%>
		</h1>
		<a href="view">View Profile</a>
		<a href="logout">Logout</a>
	</div>

</body>
</html>