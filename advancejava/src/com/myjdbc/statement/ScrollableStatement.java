package com.myjdbc.statement;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class ScrollableStatement {

    Scanner sc = new Scanner(System.in);

    void performAllOperations() {
        try {
            Connection con = DBConnection.getCon();
            Statement stmt = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);

            ResultSet rs = stmt.executeQuery("SELECT * FROM EMPLOYEE");

            System.out.println("Printing all employee in reverse order");
            rs.afterLast();
            while (rs.previous()) {
                printEmployee(rs);
            }

            System.out.println("\nPrinting all employee in normal order");
            rs.beforeFirst();
            while (rs.next()) {
                printEmployee(rs);
            }

            System.out.println("\nPrinting 3rd employee in the table");
            rs.absolute(3);
            printEmployee(rs);

            System.out.println("\nPrinting 2nd employee from current position in the table");
            rs.relative(2);
            printEmployee(rs);


        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void getLowestAndHighestSalariedEmployee() {
        try {
            Connection con = DBConnection.getCon();
            Statement stmt = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);

            ResultSet rs = stmt.executeQuery("SELECT * FROM EMPLOYEE");

            double largestSalary = Integer.MIN_VALUE;
            int largestRow = 0;

            double lowestSalary = Integer.MAX_VALUE;
            int lowestRow = 0;

            while (rs.next()) {
                double currentSalary = rs.getDouble("esal");
                if (currentSalary > largestSalary) {
                    largestSalary = currentSalary;
                    largestRow = rs.getRow();
                }
                if (currentSalary < lowestSalary) {
                    lowestSalary = currentSalary;
                    lowestRow = rs.getRow();
                }
            }

            System.out.println("Highest Salaried Employee : ");
            rs.absolute(largestRow);
            printEmployee(rs);

            System.out.println("\nLeast Salaried Employee : ");
            rs.absolute(lowestRow);
            printEmployee(rs);


        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    void incrementEmployeeSalaryById() {
        try {
            Connection con = DBConnection.getCon();
            Statement stmt = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);

            ResultSet rs = stmt.executeQuery("SELECT eid, esal FROM EMPLOYEE");

            System.out.println("Enter Employee ID : ");
            String eid = sc.nextLine().strip();

            System.out.println("Enter amount (to be incremented in the salary) : ");
            double amount = Double.parseDouble(sc.nextLine());

            while (rs.next()) {
                if (rs.getString("eid").equals(eid)) {
                    double total = amount + rs.getDouble("esal");
                    rs.updateDouble("esal", total);
                    rs.updateRow();
                    System.out.println("Salary updated successfully ");
                    break;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    private void printEmployee(ResultSet rs) throws SQLException {
        System.out.println(rs.getString("eid")
                + "     " + rs.getString("efname")
                + "     " + rs.getString("elname")
                + "     " + rs.getString("esal")
                + "     " + rs.getString("eaddress")
        );
    }

    static void main(String[] args) {
        ScrollableStatement ss = new ScrollableStatement();
//        ss.performAllOperations();
//        ss.getLowestAndHighestSalariedEmployee();

        ss.incrementEmployeeSalaryById();
    }
}
