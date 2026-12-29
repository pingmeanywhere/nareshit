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

	<%
	String fname = (String) request.getAttribute("fname");
	UserBean ub = (UserBean) application.getAttribute("userBean");

	out.println("This session belongs to : " + fname + " <br><br>");
	%>

	<form action="update" method="post">
		<h1>Update User</h1>



		<div>
			<label for="firstname">First Name</label> <input type="text"
				id="firstname" name="firstname" value="<%= ub.getFristname() %>" />
		</div>

		<div>
			<label for="lastname">Last Name</label> <input type="text"
				id="lastname" name="lastname" value="<%= ub.getLastname()() %>"  />
		</div>

		<div>
			<label for="mailid">Mail ID</label> <input type="text" id="mailid"
				name="mailid"  value="<%= ub.getMailid()() %>" />
		</div>

		<div>
			<label for="phoneno">Phone Number</label> <input type="text"
				id="phoneno" name="phoneno" value="<%= ub.getPhoneno()() %>"  />
		</div>

		<button type="submit">Register</button>

	</form>

</body>
</html>