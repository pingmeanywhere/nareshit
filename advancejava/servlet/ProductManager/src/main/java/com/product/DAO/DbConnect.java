package com.product.DAO;

import java.sql.Connection;
import java.sql.DriverManager;

public class DbConnect {

	private static Connection con = null;

	static {
		try {
			Class.forName(DbConfig.driver);
			con = DriverManager.getConnection(DbConfig.url, DbConfig.user, DbConfig.password);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	static Connection getCon() {
		return con;
	}
}
