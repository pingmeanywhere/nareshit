package com.myjdbc;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;

public class MyCallableStatement {

    static String driver = "oracle.jdbc.OracleDriver";
    static String url = "jdbc:oracle:thin:@localhost:1521:FREE";
    static String user = "aquib";
    static String password = "aquib123";

    Scanner sc = new Scanner(System.in);


    void createEmployee() {
        try {

            Class.forName(driver);
            Connection con = DriverManager.getConnection(url, user, password);

            CallableStatement cs = con.prepareCall("{call insertEmpData(?, ?, ?, ?, ?)}");

            System.out.println("Enter emp id");
            String empid = sc.nextLine();

            System.out.println("Enter emp name");
            String empname = sc.nextLine();

            System.out.println("Enter emp dessg");
            String empdesg = sc.nextLine();

            System.out.println("Enter emp base salary");
            int empbsal = Integer.parseInt(sc.nextLine());

            float totalSal = (float) (empbsal + (empbsal * 0.35) + (empbsal * 0.1));

            cs.setString(1, empid);
            cs.setString(2, empname);
            cs.setString(3, empdesg);
            cs.setInt(4, empbsal);
            cs.setFloat(5, totalSal);

            boolean isEmployeeInserted = cs.execute();

            if (!isEmployeeInserted) {
                System.out.println("Employee inserted into the database");
            } else {
                System.out.println("failed to insert imployee");
            }


        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    static void main(String[] args) {
        MyCallableStatement msc = new MyCallableStatement();
        msc.createEmployee();
    }
}
