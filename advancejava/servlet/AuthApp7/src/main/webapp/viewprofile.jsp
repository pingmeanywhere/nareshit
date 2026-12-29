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
		<%
		String fname = (String) request.getAttribute("fname");
		UserBean ub = (UserBean) application.getAttribute("userBean");

		out.println("This session belongs to : " + fname + " <br><br>");

		out.println("<u> User Profile Details </u> <br><br>");

		String pwd = ub.getPassword();

		String securePwd = pwd.charAt(0) + "*******" + pwd.charAt(pwd.length() - 1);

		out.println(ub.getUsername() + " " + securePwd + " " + ub.getFristname() + " " + ub.getLastname() + " " + ub.getMailid()
				+ " " + ub.getPhoneno());
		%>
		
		<a href="edit"> Edit</a>
		<a href="logout">Logout</a>

	</div>
</body>
</html>