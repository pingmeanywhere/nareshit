package com.emp.Servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.emp.Bean.EmpBean;
import com.emp.DAO.AddEmpDAO;

@WebServlet("/aes")
public class AddEmpServlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		EmpBean eb = new EmpBean();
		eb.setEmpid(req.getParameter("eid"));
		eb.setEmpFName(req.getParameter("efname"));
		eb.setEmpLName(req.getParameter("elname"));
		eb.setEmpSal(Integer.parseInt(req.getParameter("esal")));
		eb.setEmpAddress(req.getParameter("eaddress"));

		int rowCount = new AddEmpDAO().insertData(eb);

		if (rowCount == 0) {
			throw new RuntimeException("Unable to insert data");
		}

		req.setAttribute("msg", "Data inserted into the employee table");
		req.getRequestDispatcher("AddEmployee.jsp").forward(req, res);

	}

}
