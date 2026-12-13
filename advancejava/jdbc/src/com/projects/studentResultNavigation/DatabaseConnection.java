package com.projects.studentResultNavigation;

import java.sql.Connection;
import java.sql.DriverManager;

class DatabaseConnection {

    static String driver = "oracle.jdbc.OracleDriver";
    static String url = "jdbc:oracle:thin:@localhost:1521:FREE";
    static String user = "aquib";
    static String password = "aquib123";

    static Connection getCon() {
        Connection con = null;
        try {

            Class.forName(driver);
            con = DriverManager.getConnection(url, user, password);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}
