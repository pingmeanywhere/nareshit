package com.projects.employeeManagement;

import java.sql.Connection;
import java.sql.DriverManager;

class DbConnection {

    static String driver = "oracle.jdbc.OracleDriver";
    static String url = "jdbc:oracle:thin:@localhost:1521:FREE";
    static String user = "aquib";
    static String password = "aquib123";

    static Connection getConn() {
        Connection con = null;

        try {
            Class.forName(driver);
            con = DriverManager.getConnection(url, user, password);
            System.out.println("DATABASE CONNECTED SUCCESSFULLY");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return con;
    }
}
