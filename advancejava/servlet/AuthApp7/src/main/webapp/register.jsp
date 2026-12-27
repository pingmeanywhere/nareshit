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

.message-container {
	padding: 30px;
	text-align: center;
	border: 1px solid #ddd;
	border-radius: 8px;
	background: white;
}

.success {
	color: green;
}

.error {
	color: red;
}

a {
	display: inline-block;
	margin-top: 15px;
	padding: 10px 20px;
	background: #4f46e5;
	color: white;
	text-decoration: none;
	border-radius: 5px;
}
</style>
</head>
<body>

	<div class="message-container">
		<%
		int rowCount = (int) request.getAttribute("rowCount");

		if (rowCount == 0) {
		%>

		<div class="error">Failed to register user</div>

		<%
		} else {
		%>

		<div class="success">User registered successfully</div>
		<%
		}
		%>

	</div>
	
 	<jsp:include page="login.html"></jsp:include>

</body>
</html>