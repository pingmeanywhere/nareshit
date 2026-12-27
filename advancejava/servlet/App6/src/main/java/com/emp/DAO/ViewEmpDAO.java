package com.emp.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.emp.Bean.EmpBean;

public class ViewEmpDAO {

	public ArrayList<EmpBean> retrieveEmpData() {
		ArrayList<EmpBean> list = new ArrayList<EmpBean>();
		try {

			Connection con = DbConnect.getCon();

			PreparedStatement ps = con.prepareStatement("SELECT * FROM EMPLOYEE");

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				EmpBean eb = new EmpBean();
				eb.setEmpid(rs.getString(1));
				eb.setEmpFName(rs.getString(2));
				eb.setEmpLName(rs.getString(3));
				eb.setEmpSal(rs.getInt(4));
				eb.setEmpAddress(rs.getString(5));

				list.add(eb);
			}
			
			System.out.println(list);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}

}
