package com.user.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.user.Bean.UserBean;

public class InsertUserDAO {

	public int insertUser(UserBean ub) {
		int rowCount = 0;

		try {

			Connection con = DbConnect.getCon();

			PreparedStatement ps = con.prepareStatement("INSERT INTO APPUSER  VALUES (?, ?, ?)");
			ps.setString(1, ub.getName());
			ps.setString(2, ub.getEmail());
			ps.setString(3, ub.getPassword());

			rowCount = ps.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rowCount;
	}
}
