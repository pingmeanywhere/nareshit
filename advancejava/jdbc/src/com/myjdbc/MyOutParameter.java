package com.myjdbc;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Types;
import java.util.Scanner;

public class MyOutParameter {

    /*
        CREATE OR REPLACE PROCEDURE retrieveEmployeeData(eid NUMBER, ename OUT VARCHAR2, edesg OUT VARCHAR2,
         ebsal OUT NUMBER, etsal OUT NUMBER) IS
        BEGIN
            SELECT empname, empdesg INTO ename, edesg FROM empdata WHERE empid = eid;
            SELECT empbsal, emptsal INTO ebsal, etsal FROM empsal WHERE empid = eid;
        END;
     */


    static String driver = "oracle.jdbc.OracleDriver";
    static String url = "jdbc:oracle:thin:@localhost:1521:FREE";
    static String user = "aquib";
    static String password = "aquib123";

    Scanner sc = new Scanner(System.in);


    void getEmployeeDataById() {

        System.out.println("Trying to retrieve employee by id");
        try {

            Class.forName(driver);
            Connection con = DriverManager.getConnection(url, user, password);


            CallableStatement cs = con.prepareCall("{call retrieveEmployeeData(?, ?, ?, ?, ?)}");

            System.out.println("Enter you emp id");
            String eid = sc.nextLine();

            cs.setString(1, eid);
            cs.registerOutParameter(2, Types.VARCHAR);
            cs.registerOutParameter(3, Types.VARCHAR);
            cs.registerOutParameter(4, Types.NUMERIC);
            cs.registerOutParameter(5, Types.FLOAT);

            cs.execute();

            System.out.println("Employee ID : " + eid);
            System.out.println("Employee Name : " + cs.getString(2));
            System.out.println("Employee Desg : " + cs.getString(3));
            System.out.println("Employee Basic Salary : " + cs.getInt(4));
            System.out.println("Employee Total Salary : " + cs.getFloat(5));


        } catch (Exception e) {
            e.printStackTrace();
        }

    }


    /*

        CREATE OR REPLACE FUNCTION retrieveTotalSal (eid VARCHAR2) RETURN NUMBER
        AS etsal NUMBER;
        BEGIN
            SELECT emptsal INTO etsal FROM empsal WHERE empid = eid;
            RETURN etsal;
        END;
        /

     */

    void method3 () {
        System.out.println("Getting total sal by function");
        try {

            Class.forName(driver);
            Connection con = DriverManager.getConnection(url, user, password);

            CallableStatement cs = con.prepareCall("{call ?:= retrieveTotalSal(?)}");

            System.out.println("Enter you emp id");
            String eid = sc.nextLine();

            cs.setString(2, eid);
            cs.registerOutParameter(1, Types.FLOAT);

            cs.execute();

            System.out.println(cs.getFloat(1));
            System.out.println("Employee ID : " + eid);
            System.out.println("Employee Total Salary : " + cs.getFloat(1));


        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    static void main(String[] args) {
        MyOutParameter mop = new MyOutParameter();
        mop.method3();
    }
}
