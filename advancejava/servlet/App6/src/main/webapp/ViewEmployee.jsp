<%@page import="java.util.Iterator"%>
<%@page import="com.emp.Bean.EmpBean"%>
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

		<h1>

			<%
			ArrayList<EmpBean> list = (ArrayList<EmpBean>) request.getAttribute("list");

			if (list.isEmpty()) {
				out.println("Not Data Fount <br>");
			} else {
				Iterator<EmpBean> it = list.listIterator();

				while (it.hasNext()) {
					EmpBean eb = it.next();
					out.println(eb.getEmpid() + " " + eb.getEmpFName() + " " + eb.getEmpLName() + " " + eb.getEmpSal() + " "
					+ eb.getEmpAddress() + " <br>");
				}
			}
			%>

		</h1>


	</div>
	
</body>
</html>