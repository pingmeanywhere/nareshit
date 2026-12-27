package com.emp.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.emp.Bean.EmpBean;

public class AddEmpDAO {

	public int insertData(EmpBean eb) {

		int rowCount = 0;

		try {

			Connection con = DbConnect.getCon();

			PreparedStatement ps = con.prepareStatement("INSERT INTO EMPLOYEE VALUES (?, ?, ?, ?, ?)");
			ps.setString(1, eb.getEmpid());
			ps.setString(2, eb.getEmpFName());
			ps.setString(3, eb.getEmpLName());
			ps.setInt(4, eb.getEmpSal());
			ps.setString(5, eb.getEmpAddress());

			rowCount = ps.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rowCount;
	}

}
