<%@page import="com.product.Bean.ProductBean"%>
<%@page import="java.util.ArrayList"%>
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
		<h1>Products are :</h1>
		<%
		ArrayList<ProductBean> list = (ArrayList<ProductBean>) request.getAttribute("list");

		if (list.isEmpty()) {
			out.println("No records found");
		} else {

			for (ProductBean pb : list) {
				out.println("<h3> " + pb.getCode() + "   " + pb.getName() + "   " + pb.getCompany() + "   " + pb.getPrice()
				+ "  " + pb.getQuantity() + " </h3>");
			}
		}
		%>
	</div>

	<jsp:include page="index.html"></jsp:include>

</body>
</html>