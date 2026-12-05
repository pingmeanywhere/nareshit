package com.myjdbc.callableStatement;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Types;
import java.util.Scanner;

public class IntroductionToCallableStatement {

    Scanner sc = new Scanner(System.in);

    void callMyProcedureIn() {

        /*
            CREATE OR REPLACE PROCEDURE insertEmployeeData
            (
                peid VARCHAR2,
                pename VARCHAR2,
                pedesg VARCHAR2,
                pebsal NUMBER,
                petsal NUMBER
            )
            IS
            BEGIN
                INSERT INTO empdata VALUES (peid, pename, pedesg);
                INSERT INTO empsal VALUES (peid, pebsal, petsal);
            END;
            /
        */

        try {
            Connection con = DbConnection.getCon();

            CallableStatement cs = con.prepareCall("{call insertEmployeeData(?, ?, ?, ?, ?)}");

            System.out.println("Enter Employee ID : ");
            String empid = sc.nextLine();

            System.out.println("Enter Employee name : ");
            String empname = sc.nextLine();

            System.out.println("Enter Employee dessg : ");
            String empdesg = sc.nextLine();

            System.out.println("Enter Employee basic salary : ");
            int empbsal = Integer.parseInt(sc.nextLine());

            double totalSal = (double) (empbsal + (empbsal * 0.35) + (empbsal * 0.1));

            cs.setString(1, empid);
            cs.setString(2, empname);
            cs.setString(3, empdesg);
            cs.setDouble(4, empbsal);
            cs.setDouble(5, totalSal);

            boolean isInserted = cs.execute();

            if (!isInserted) {
                System.out.println("Employee Data Inserted Into the table");
            } else {
                System.out.println("Failed to insert employee data");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    void callMyProcedureInOut() {

        /*
            CREATE OR REPLACE PROCEDURE getEmployeeTotalSalary
            (
            peid VARCHAR2,
            pename OUT VARCHAR2,
            ptsal OUT NUMBER
            )
            IS
            BEGIN
                SELECT empname INTO pename FROM empdata WHERE empid=peid;
                SELECT emptsal INTO ptsal FROM empsal WHERE empid=peid;
            END;
            /
        */

        try {
            System.out.println("Getting Employee Total Salary");
            Connection con = DbConnection.getCon();
            CallableStatement cs = con.prepareCall("{call getEmployeeTotalSalary(?, ?, ?)}");

            System.out.println("Enter empid : ");
            String empid = sc.nextLine().strip();

            cs.setString(1, empid);

            // Here you are setting index for OUT parameter
            cs.registerOutParameter(2, Types.VARCHAR);
            cs.registerOutParameter(3, Types.DOUBLE);

            cs.execute();

            System.out.println("Employee ID : " + empid);
            System.out.println("Employee Name : " + cs.getString(2));
            System.out.println("Employee Total Salary : " + cs.getDouble(3));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    void callMyFunction() {

        /*
            CREATE OR REPLACE FUNCTION getEmployeeSalaryAfterTax
            (
            peid VARCHAR2,
            ptax NUMBER
            )
            RETURN NUMBER
            IS
                vtsal NUMBER := 0;
                vbsal NUMBER := 0;
            BEGIN
                SELECT empbsal INTO vbsal FROM empsal WHERE empid = peid;
                vtsal := vbsal - (vbsal * ptax / 100);
                RETURN vtsal;
            END;
            /
        */

        try {

            System.out.println("Calculating employee total salary after tax");
            Connection con = DbConnection.getCon();

            CallableStatement cs = con.prepareCall("{call ?:= getEmployeeSalaryAfterTax(?, ?)}");

            System.out.println("Enter Employee ID : ");
            String empid = sc.nextLine();

            System.out.println("Enter Tax (In Percentage) : ");
            double tax = Double.parseDouble(sc.nextLine());

            cs.registerOutParameter(1, Types.DOUBLE);
            cs.setString(2, empid);
            cs.setDouble(3, tax);

            cs.execute();

            System.out.println("Employee ID : " + empid);
            System.out.println("Tax To Be Deducted (%) : " + tax);
            System.out.println("Employee Total Salary (After Tax) : " + cs.getDouble(1));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    static void main(String[] args) {
        IntroductionToCallableStatement mycs = new IntroductionToCallableStatement();

//        mycs.callMyProcedureIn();
//        mycs.callMyProcedureInOut();
        mycs.callMyFunction();
    }

}
