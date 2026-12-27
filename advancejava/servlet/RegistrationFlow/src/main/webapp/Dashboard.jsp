<%@page import="com.user.Bean.UserBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>

<style>
body {
	display: flex;
	align-items: center;
	justify-content: center;
	margin: 0;
	padding: 0;
	box-sizing: border-box;
	height: 100vh;
}

.dashboard {
	padding: 30px 100px;
	display: flex;
	flex-direction: column;
	gap: 10px;
	background-color: olivedrab;
	border-radius: 8px;
	font-weight: bold;
	font-family: Arial;
	font-size: 20px
}
</style>
</head>
<body>
	<div class="dashboard">
		<%
		UserBean ub = (UserBean) request.getAttribute("user");
		String password = (String) request.getAttribute("password");

		if (!ub.getPassword().equals(password)) {
			out.println("<div> Invalid Credentials </div>");
		} else {
			out.println("<div>Name : " + ub.getName() + "</div>");
			out.println("<div>Email : " + ub.getEmail() + "</div>");
			out.println("<div>Session : Active</div>");
		}
		%>

	</div>


</body>
</html>