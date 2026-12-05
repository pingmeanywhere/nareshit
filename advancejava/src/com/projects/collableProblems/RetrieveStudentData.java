package com.projects.collableProblems;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Types;
import java.util.Scanner;

public class RetrieveStudentData {

    /*
        CREATE OR REPLACE PROCEDURE getStudentCourseDetails (
            pid NUMBER,
            name OUT VARCHAR2,
            email OUT VARCHAR2,
            course OUT VARCHAR2,
            fee OUT NUMBER
        )
        IS
        BEGIN
            SELECT name, email
            INTO name, email
            FROM stdata
            WHERE id = pid;

            SELECT name, fee
            INTO course, fee
            FROM stcourse
            WHERE sid = pid;

        END;
        /
     */

    static String driver = "oracle.jdbc.OracleDriver";
    static String url = "jdbc:oracle:thin:@localhost:1521:FREE";
    static String user = "aquib";
    static String password = "aquib123";

    Scanner sc = new Scanner(System.in);


    public void getStudentDetails() {
        try {

            Class.forName(driver);
            Connection con = DriverManager.getConnection(url, user, password);

            CallableStatement cs = con.prepareCall("{call getStudentCourseDetails(?, ?, ?, ?, ?)}");

            System.out.println("Enter student Id : ");
            int sid = Integer.parseInt(sc.nextLine());

            cs.setInt(1, sid);
            cs.registerOutParameter(2, Types.VARCHAR);
            cs.registerOutParameter(3, Types.VARCHAR);
            cs.registerOutParameter(4, Types.VARCHAR);
            cs.registerOutParameter(5, Types.NUMERIC);

            cs.execute();

            System.out.println("Procedure Executed Successfully");

            System.out.println("Student ID : " + sid);
            System.out.println("Student Name : " + cs.getString(2));
            System.out.println("Student Email : " + cs.getString(3));
            System.out.println("Course Name : " + cs.getString(4));
            System.out.println("Course Fee : " + cs.getInt(5));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }




    /*
        CREATE OR REPLACE FUNCTION calculateAnnualSalary
        (
            psal NUMBER
        ) RETURN NUMBER
        IS
            vsal NUMBER := 0;
        BEGIN
            vsal := psal * 12;
            RETURN vsal;
        END;
        /
     */


    void calculateAnnualSalary() {
        try {

            Class.forName(driver);
            Connection con = DriverManager.getConnection(url, user, password);

            CallableStatement cs = con.prepareCall("{call ?:= calculateAnnualSalary(?)}");

            System.out.println("Enter Salary (Monthly) : ");
            double salary = Double.parseDouble(sc.nextLine());

            cs.registerOutParameter(1, Types.FLOAT);
            cs.setDouble(2, salary);

            cs.execute();

            System.out.println("Calculate Annual Salary Executed Successfully");
            System.out.println("Monthly Salary : " + salary);
            System.out.println("Annual Salary : " + cs.getDouble(1));


        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void main(String[] args) {
//        new RetrieveStudentData().getStudentDetails();
        new RetrieveStudentData().calculateAnnualSalary();
    }
}
