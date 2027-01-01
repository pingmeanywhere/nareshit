package com.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.Bean.BookUserBean;

public class BookUserDAO {

	public int registerUser(BookUserBean ub) {
		int rowCount = 0;

		try {

			Connection con = DbConnect.getCon();
			PreparedStatement ps = con.prepareStatement("INSERT INTO BOOKUSER VALUES(?, ?, ?)");
			ps.setString(1, ub.getFullname());
			ps.setString(2, ub.getEmail());
			ps.setString(3, ub.getPassword());

			rowCount = ps.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rowCount;
	}

}
