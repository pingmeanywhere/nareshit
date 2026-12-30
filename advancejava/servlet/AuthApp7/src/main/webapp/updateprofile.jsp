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
		String fname = (String) request.getAttribute("fname");
		out.println("<div> This session belongs to : " + fname + " </div>");
		out.println("<div> " + msg + "</div>");
		%>
	</div>

</body>
</html>