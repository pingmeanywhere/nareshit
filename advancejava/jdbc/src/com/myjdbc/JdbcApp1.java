package com.myjdbc;

import java.sql.Connection;
import java.sql.DriverManager;

public class JdbcApp1 {


    String driver = "oracle.jdbc.OracleDriver";
    String dbUrl = "jdbc:oracle:thin:@localhost:1521:FREE";
    String username = "aquib";
    String password = "aquib123";

    void connect() {
        System.out.println("Connecting to the database");

        try {

            Class.forName(driver);
            Connection con = DriverManager.getConnection(dbUrl, username, password);

            System.out.println("Connection created");
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void main(String[] args) {
        JdbcApp1 obj = new JdbcApp1();
        obj.connect();

    }
}
