package com.myjdbc.statement;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class IntroductionToStatement {

    Scanner sc = new Scanner(System.in);

    void getAllEmployees() {

        try {

            Connection con = DBConnection.getCon();

            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery("SELECT * FROM EMPLOYEE");

            while (rs.next()) {
                System.out.println(rs.getString("eid")
                        + "     " + rs.getString("efname")
                        + "     " + rs.getString("elname")
                        + "     " + rs.getString("esal")
                        + "     " + rs.getString("eaddress")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }


    void getEmployeeById() {

        try {

            Connection con = DBConnection.getCon();
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM EMPLOYEE");

            System.out.println("Enter Employee ID : ");
            String eid = sc.nextLine().strip();

            boolean employeeNotFound = true;
            while (rs.next()) {
                if (rs.getString("eid").equals(eid)) {
                    System.out.println(rs.getString("eid")
                            + "     " + rs.getString("efname")
                            + "     " + rs.getString("elname")
                            + "     " + rs.getString("esal")
                            + "     " + rs.getString("eaddress")
                    );
                    employeeNotFound = false;
                    break;
                }
            }

            if (employeeNotFound) {
                System.out.println("Employee does not exists with employee id : " + eid);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    static void main(String[] args) {
        IntroductionToStatement its = new IntroductionToStatement();
//        its.getAllEmployees();
        its.getEmployeeById();
    }
}
