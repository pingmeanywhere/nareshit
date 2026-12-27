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
	justify-content: center;
	align-items: center;
	height: 100vh;
	font-family: Arial;
	background: #f4f6f9;
}

.dashboard {
	padding: 25px;
	width: 300px;
	background: white;
	border: 1px solid #ddd;
	border-radius: 8px;
}

.dashboard div {
	margin: 10px 0;
}

.error {
	color: red;
	text-align: center;
}

h2 {
	color: #3730a3;
	text-align: center;
}

.user-actions {
	display: flex;
	flex-direction: column;
	gap: 8px;
	padding: 8px;
	justify-content: center;
	align-items: center;
}

.user-actions a {
	text-decoration: none;
	border: 1px solid #111;
	padding: 8px 16px;
	border-radius: 4px;
}
</style>

</head>
<body>


	<div class="dashboard">

		<%
		UserBean user = (UserBean) request.getAttribute("user");
		if (user == null) {
		%>

		<div class="error">Invalid Username or Password!</div>

		<%
		} else {
		%>

		<div class="user-actions">
			<h3>Welcome , <%=user.getFristname()%></h3>
			<a href="profile.jsp">View Profile </a> <a href="logout">Logout</a>

			<h2>User Dashboard</h2>
		</div>

		<div>
			Name:
			<%=user.getFristname()%></div>
		<div>
			Last Name:
			<%=user.getLastname()%></div>
		<div>
			Username:
			<%=user.getUsername()%></div>
		<div>
			Email:
			<%=user.getMailid()%></div>
		<div>
			Phone No:
			<%=user.getPhoneno()%></div>
		<a href="logout">Logout</a>

		<%
		}
		%>

	</div>

</body>
</html>