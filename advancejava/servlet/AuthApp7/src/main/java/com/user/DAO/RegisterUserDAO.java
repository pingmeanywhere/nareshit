package com.user.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.user.Bean.UserBean;

public class RegisterUserDAO {

	public int insertUserData(UserBean ub) {
		int rowCount = 0;
		try {

			Connection con = DbConnect.getCon();

			PreparedStatement pstmt = con.prepareStatement("INSERT INTO APPUSER VALUES (?, ?, ?, ?, ?, ?)");

			pstmt.setString(1, ub.getUsername());
			pstmt.setString(2, ub.getPassword());
			pstmt.setString(3, ub.getFristname());
			pstmt.setString(4, ub.getLastname());
			pstmt.setString(5, ub.getMailid());
			pstmt.setString(6, ub.getPhoneno());

			rowCount = pstmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rowCount;
	}

}
