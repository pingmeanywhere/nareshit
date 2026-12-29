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
	color: #4f46e5;
	text-decoration: none;
	border-radius: 5px;
}
</style>
</head>
<body>

	<div class="message-container">
		<%
		String msg = (String) request.getAttribute("msg");
		out.println("<div> " + msg + "</div>");
		%>

	</div>

	<jsp:include page="login.html"></jsp:include>

</body>
</html>