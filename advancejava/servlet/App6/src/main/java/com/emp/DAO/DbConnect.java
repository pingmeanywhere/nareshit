package com.emp.DAO;

import java.sql.Connection;
import java.sql.DriverManager;

public class DbConnect {
	
	private static Connection con = null;
	private DbConnect () {}
	
	static {
		try {
			
			Class.forName(DBInfo.driver);
			con = DriverManager.getConnection(DBInfo.DBurl, DBInfo.uname, DBInfo.pwd);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public static Connection getCon () {
		return con;
	}

}
