package com.user.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.user.Bean.UserBean;

public class LoginUserDAO {

	public UserBean getUser(String username, String password) {
		UserBean user = null;

		try {

			Connection con = DbConnect.getCon();

			PreparedStatement pstmt = con.prepareStatement("SELECT * FROM APPUSER WHERE username= ? AND password = ?");

			pstmt.setString(1, username);
			pstmt.setString(2, password);

			ResultSet rs = pstmt.executeQuery();

			if (rs.next()) {
				user = new UserBean();
				user.setFristname(rs.getString("firstname"));
				user.setLastname(rs.getString("lastname"));
				user.setUsername(rs.getString("username"));
				user.setPassword(rs.getString("password"));
				user.setMailid(rs.getString("mailid"));
				user.setPhoneno(rs.getString("phoneno"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return user;
	}

}
