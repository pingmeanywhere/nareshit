package com.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.Bean.AdminBean;

public class AdminLoginDAO {

	public AdminBean loginAdmin(String uname, String pword) {

		AdminBean admin = null;

		try {

			Connection con = DbConnect.getCon();

			PreparedStatement ps = con.prepareStatement("SELECT * FROM NADMIN  WHERE  UNAME  = ? AND  PWORD  = ?");
			ps.setString(1, uname);
			ps.setString(2, pword);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				admin = new AdminBean();

				admin.setUname(rs.getString(1));
				admin.setPwrod(rs.getString(2));
				admin.setFname(rs.getString(3));
				admin.setLanme(rs.getString(4));
				admin.setAddr(rs.getString(5));
				admin.setMid(rs.getString(6));
				admin.setPhno(rs.getString(7));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return admin;

	}

}
