package com.projects.jdbcMetadata;

import java.sql.*;

public class UnderstandingMetadata {


    void mydbmetadata() {
        try {

            Connection con = DbConnection.getConn();

            DatabaseMetaData dbmd = con.getMetaData();

            System.out.println("DB Name : " + dbmd.getDatabaseProductName());
            System.out.println("DB Version : " + dbmd.getDatabaseProductVersion());
            System.out.println("DB Major Version : " + dbmd.getDatabaseMajorVersion());
            System.out.println("DB Minor Version : " + dbmd.getDatabaseMinorVersion());
            System.out.println("DB Driver : " + dbmd.getDriverName());
            System.out.println("DB Driver Version : " + dbmd.getDriverVersion());

            System.out.println("SUPPORTED BY THE DRIVER Major : " + dbmd.getDriverMajorVersion());
            System.out.println("SUPPORTED BY THE DRIVER Minor : " + dbmd.getDriverMinorVersion());

            System.out.println("DB USER NAME : " + dbmd.getUserName());
            System.out.println("DB URL : " + dbmd.getURL());


        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void myResultSetMetadata() {

        String sqlQuery = "SELECT * FROM EMPLOYEE";
        try {

            Connection con = DbConnection.getConn();

            PreparedStatement ps = con.prepareStatement(sqlQuery);

            ResultSet rs = ps.executeQuery();

            ResultSetMetaData rsmd = rs.getMetaData();

            System.out.println("TABLE NAME : "  + rsmd.getCatalogName(1));


//            System.out.println(con.getMetaData().getTables("EMPLOYEE"));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    static void main(String[] args) {
        UnderstandingMetadata umd = new UnderstandingMetadata();
//        umd.mydbmetadata();
        umd.myResultSetMetadata();
    }
}
