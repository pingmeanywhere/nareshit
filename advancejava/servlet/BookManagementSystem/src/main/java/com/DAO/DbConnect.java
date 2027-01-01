package com.DAO;

import java.sql.Connection;
import java.sql.DriverManager;

public class DbConnect {

	static Connection con = null;

	static {

		try {
			Class.forName(DbInfo.driver);
			con = DriverManager.getConnection(DbInfo.dbUrl, DbInfo.user, DbInfo.password);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public static Connection getCon() {
		return con;
	}

}
