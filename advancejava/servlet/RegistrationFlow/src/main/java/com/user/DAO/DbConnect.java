package com.user.DAO;

import java.sql.Connection;
import java.sql.DriverManager;

public class DbConnect {

	private static Connection con = null;

	private DbConnect() {
	}

	static {
		try {

			Class.forName(DbInfo.driver);
			con = DriverManager.getConnection(DbInfo.DBurl, DbInfo.uname, DbInfo.pwd);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static Connection getCon() {
		return con;
	}

}
