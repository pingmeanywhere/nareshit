<%@page import="com.Bean.AdminBean"%>
<%@page import="com.Bean.ProductBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<%
	ProductBean pb = (ProductBean) request.getAttribute("pb");
	AdminBean admin = (AdminBean) session.getAttribute("admin");
	if (pb == null) {
		out.println("Invalid request");
	} else {
	%>
	<form action="update-product" method="post">

		<h1>Product Details To be edited</h1>


		<div>
			<label>Edit Product Price</label> <input type="number" name="pprice"
				value="<%=pb.getPprice()%>">
		</div>
		<div>
			<label>Edit Product quantity</label> <input type="number" name="pqty"
				value="<%=pb.getPqty()%>">
		</div>

		<button type="submit">Save Changes</button>
	</form>
	<%
	}
	%>

</body>
</html>