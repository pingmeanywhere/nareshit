package com.myjdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;
import java.util.TreeSet;

public class MyDbConnection {


    String url = "jdbc:oracle:thin:@localhost:1521:FREE";
    String user = "aquib";
    String password = "aquib123";
    String driver = "oracle.jdbc.OracleDriver";

    public boolean checkEmployee(String fname) {
        boolean isFound = false;
        try {

            Class.forName(driver);

            Connection con = DriverManager.getConnection(url, user, password);

            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery("SELECT * FROM EMPLOYEE");

            while (rs.next()) {
                String temp = rs.getString(2);
                if (temp.equalsIgnoreCase(fname)) {
                    isFound = true;
                    break;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return isFound;
    }

    public void sortedMethod() {
        try {

            Class.forName(driver);

            Connection con = DriverManager.getConnection(url, user, password);

            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery("SELECT * FROM EMPLOYEE");

            TreeSet<Employee> list = new TreeSet<>();

            while (rs.next()) {
                list.add(new Employee(rs.getString(1), rs.getString(2), rs.getInt(4)));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void connect() {

        try {
            Class.forName(driver);

            Connection con = DriverManager.getConnection(url, user, password);

            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery("SELECT * FROM EMPLOYEE");

            System.out.println("DATE STORED IN RESULT SET");

            while (rs.next()) {
                System.out.println(rs.getString("EID") + " | " + rs.getString(2) + " | " + rs.getString(3) + " | "
                        + rs.getInt(4) + " | " + rs.getString(5));
            }
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    static void main(String[] args) {

        MyDbConnection mdbc = new MyDbConnection();

        mdbc.sortedMethod();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter First name");

        boolean isFound = mdbc.checkEmployee(sc.next());
        if (isFound) {
            System.out.println("FOund");
        } else {
            System.out.println("NOT FOUND");
        }

        sc.close();
    }


    // Inner static Employee Class
    static class Employee implements Comparable<Employee> {
        String eid;
        String fname;
        int esal;

        public Employee(String eid, String fname, int esal) {
            this.eid = eid;
            this.fname = fname;
            this.esal = esal;
        }

        @Override
        public int compareTo(Employee o) {
            return this.esal - o.esal;
        }

        @Override
        public String toString() {
            return "Employee [eid=" + eid + ", fname=" + fname + ", esal=" + esal + "]";
        }

    }

}

