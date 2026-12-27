package com.user.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.user.Bean.UserBean;

public class GetUserDAO {

	public UserBean getUser(String email) {
		UserBean user = new UserBean();

		try {

			Connection con = DbConnect.getCon();

			PreparedStatement ps = con.prepareStatement("SELECT  * FROM APPUSER WHERE EMAIL  = ?");
			ps.setString(1, email);
			ResultSet rs = ps.executeQuery();

			if (!rs.next()) {
				return null;
			}

			user.setName(rs.getString(1));
			user.setEmail(rs.getString(2));
			user.setPassword(rs.getString(3));

			System.out.println("USER RETRIEVED SUCCESSFULLY");

		} catch (Exception e) {
			e.printStackTrace();
		}

		return user;
	}
}
