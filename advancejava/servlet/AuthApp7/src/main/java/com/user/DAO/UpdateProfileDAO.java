package com.user.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.user.Bean.UserBean;

public class UpdateProfileDAO {

	public int updateUser(UserBean ub) {

		int rowCount = 0;

		try {

			Connection con = DbConnect.getCon();

			PreparedStatement ps = con.prepareStatement(
					"UPDATE  APPUSER SET FIRSTNAME  = ?, LASTNAME  = ?, MAILID  = ?, PHONENO  = ? WHERE USERNAME  = ?");
			ps.setString(1, ub.getFristname());
			ps.setString(2, ub.getLastname());
			ps.setString(3, ub.getMailid());
			ps.setString(4, ub.getPhoneno());
			ps.setString(5, ub.getUsername());

			rowCount = ps.executeUpdate();
			

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rowCount;
	}

}
