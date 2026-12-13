package com.myjdbc.jdbcMetadata;

import javax.sql.RowSetMetaData;
import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.RowSetFactory;
import javax.sql.rowset.RowSetProvider;
import java.sql.*;
import java.util.Scanner;

public class IntroductionToJdbcMetadata {

    static String driver = "oracle.jdbc.OracleDriver";
    static String url = "jdbc:oracle:thin:@localhost:1521:FREE";
    static String user = "aquib";
    static String password = "aquib123";

    Scanner sc = new Scanner(System.in);

    Connection getCon() {
        Connection con = null;

        try {
            Class.forName(driver);
            con = DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }


    String getEmployeeQuery = "SELECT efname, elname FROM EMPLOYEE WHERE EID = ?";

    void method1() {
        try {

            Connection con = getCon();

            PreparedStatement ps = con.prepareStatement(getEmployeeQuery);
            ps.setString(1, "101");
            ResultSet rs = ps.executeQuery();


            DatabaseMetaData dmd = con.getMetaData();

            System.out.println(dmd.getDatabaseProductName());
            System.out.println(dmd.getDatabaseProductVersion());
            System.out.println(dmd.getDriverName());
            System.out.println(dmd.supportsStoredProcedures());


            ParameterMetaData pmd = ps.getParameterMetaData();

            System.out.println(pmd.getParameterCount());
            System.out.println(pmd.getParameterType(1));
            System.out.println(pmd.getParameterMode(1));
            System.out.println(pmd.isNullable(1));


            ResultSetMetaData rmd = rs.getMetaData();

            System.out.println(rmd.getColumnCount());
            System.out.println(rmd.getColumnName(1));
            System.out.println(rmd.getColumnDisplaySize(1));
            System.out.println(rmd.isAutoIncrement(1));


            // RowSet
            RowSetFactory rsf = RowSetProvider.newFactory();
            CachedRowSet crs = rsf.createCachedRowSet();

            crs.setCommand(getEmployeeQuery);
            crs.setUrl(url);
            crs.setUsername(user);
            crs.setPassword(password);
            crs.setString(1, "101");

            crs.execute();
            System.out.println("ROWSET : ");
            RowSetMetaData rsmd = (RowSetMetaData) crs.getMetaData();

            System.out.println(rsmd.getColumnCount());
            System.out.println(rsmd.getColumnName(1));
            System.out.println(rsmd.getColumnType(1));


        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    static void main(String[] args) {
        IntroductionToJdbcMetadata itjm = new IntroductionToJdbcMetadata();
        itjm.method1();
    }
}
