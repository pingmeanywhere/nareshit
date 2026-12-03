package com.myjdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class MyInsensitiveResultSet {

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

    // SQL Query
    String readSqlQuery = "SELECT * FROM EMPLOYEE";
    String updateSqlQuery = "SELECT eid, efname, esal FROM EMPLOYEE";


    public void method1() {

        try {

            Connection con = getCon();
            Statement stmt = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            ResultSet rs = stmt.executeQuery(readSqlQuery);


            // Backward
            System.out.println("Backward");
            rs.afterLast();
            while (rs.previous()) {
                printData(rs);
            }

            // forward
            System.out.println();
            System.out.println("Forward");
            while (rs.next()) {
                printData(rs);
            }

            rs.absolute(-4);
            System.out.println("\nPrint Tommy Data");
            printData(rs);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void method2() {
        try {

            Connection con = getCon();

            Statement stmt = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            ResultSet rs = stmt.executeQuery(updateSqlQuery);

            System.out.println("Enter the empoyee id to update : ");
            String id = sc.nextLine().strip();

            System.out.println("Enter the new salary for employee : ");
            int salary = Integer.parseInt(sc.nextLine().strip());


            int count = 0;
            while (rs.next()) {
                if (count > 0) {
                    count++;
                }
                if (id.equals(rs.getString(1))) {
                    rs.updateInt("esal", salary);
                    rs.updateRow();
                    count++;
                }
            }


            System.out.println("Do you want to view the updated data : ");
            char ch = sc.nextLine().toLowerCase().strip().charAt(0);

            rs.relative(-count);

            switch (ch) {
                case 'y' -> {
                    System.out.println(rs.getString("eid")
                            + " " + rs.getString("efname") + " " + rs.getInt("esal"));
                }
                case 'n' -> {
                    System.out.println("Thank You!!!");
                    System.exit(0);
                }
                default -> {
                    System.out.println("Invalid Input");
                }
            }


        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // Helper Method
    private void printData(ResultSet rs) throws Exception {

        System.out.println(rs.getString("eid")
                + " " + rs.getString("efname")
                + " " + rs.getString("elname")
                + " " + rs.getInt("esal")
                + " " + rs.getString("eaddress"));
    }

    static void main(String[] args) {
        MyInsensitiveResultSet mirs = new MyInsensitiveResultSet();
        mirs.method2();
    }
}
