package com.user.DAO;

import java.sql.Connection;
import java.sql.DriverManager;

public class DbConnect {

	private static Connection con = null;

	static {
		try {

			Class.forName(DbInfo.driver);
			con = DriverManager.getConnection(DbInfo.url, DbInfo.username, DbInfo.password);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static Connection getCon() {
		return con;
	}

}
