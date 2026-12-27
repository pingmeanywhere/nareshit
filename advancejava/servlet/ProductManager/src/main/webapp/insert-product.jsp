<%@page import="com.product.Bean.ProductBean"%>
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
		int rowCount = (int) request.getAttribute("rowCount");

		if (rowCount == 0) {
			out.println("Failed to insert the product record");
		} else {
			out.println("Product inserted successfully");
		}
		%>
	</div>

</body>
</html>