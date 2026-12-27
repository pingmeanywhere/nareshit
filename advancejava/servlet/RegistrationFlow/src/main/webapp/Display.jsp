<%@page import="com.user.Bean.UserBean"%>
<%@page import="java.util.Enumeration"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style>
.alert-success {
	background-color: #038b30;
	padding: 8px 20px;
	color: #fff;
	letter-spacing: 1px;
	border-radius: 4px;
	width: fit-content;
	max-height: 20px;
	margin-top: 8px;
}

.box {
	display: flex;
	height: 100vh;
	align-items: center;
	justify-content: center;
}

.or-login {
	display: flex;
	flex-direction: column;
	align-items: center;
	justify-content: center;
}

.or-login a {
	text-decoration: none;
	font-weight: bold;
	padding: 8px 20px;
	color: #038b30;
}
</style>
</head>
<body>



	<%
	UserBean user = (UserBean) request.getAttribute("user");
	if (user != null) {
	%>


	<div class="box">

		<div class="alert-success">
			Welcome,
			<%=user.getName()%>
		</div>

		<div class="alert-success">Data Inserted Successfully of user</div>
		<div class="or-login">
			<a href="http://localhost:8086/RegistrationFlow/"> Go to home </a> <a
				href="Login.html"> Click Here To Login </a>
		</div>
	</div>


	<%
	}
	%>

</body>
</html>