package com.projects.studentResultNavigation;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class StudentResultNavigationSystem {

    Scanner sc = new Scanner(System.in);


    String displayAllQuery = "SELECT * FROM student";

    void checkAllNavigations() {

        try {

            Connection con = DatabaseConnection.getCon();

            Statement stmt = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);

            ResultSet rs = stmt.executeQuery(displayAllQuery);

            System.out.println("3.Display all records using next().");
            while (rs.next()) {
                printData(rs);
            }

            System.out.println("\n4.Display all records in reverse order using last() and previous().");
            while (rs.previous()) {
                printData(rs);
            }

            System.out.println("\n5.Display the first record using first().");
            rs.first();
            printData(rs);

            System.out.println("\n6.Display the last record using last().");
            rs.last();
            printData(rs);

            System.out.println("\n7.Display the 4th record using absolute(4).");
            rs.absolute(4);
            printData(rs);

            System.out.println("\n8.Display the 2nd record from the end using absolute(-2).");
            rs.absolute(-2);
            printData(rs);

            rs.beforeFirst();
            System.out.println("\n9.\tMove forward by 2 records using relative(2).");
            rs.relative(2);
            printData(rs);

            System.out.println("\n9.\tMove backward by 1 records using relative(-1).");
            rs.relative(-1);
            printData(rs);

            System.out.println("\n11.\tCheck cursor status using isFirst(), isLast(), isBeforeFirst(), and isAfterLast().");
            System.out.println(rs.isFirst());
            System.out.println(rs.isLast());
            System.out.println(rs.isBeforeFirst());
            System.out.println(rs.isAfterLast());

            System.out.println("\n12.\tUse beforeFirst() and afterLast() and observe cursor behavior.");
            rs.afterLast();   // After the last row
            rs.beforeFirst(); // Before the first row

            System.out.println("\n13.\tDisplay the current row number using getRow().");
            System.out.println(rs.getRow());


            // Highest and Lowest Marks

            double highestMarks = 0;
            double lowestMarks = 100;

            int highestRow = 0;
            int lowestRow = 0;

            while (rs.next()) {
                double marks = rs.getDouble("marks");
                if (marks > highestMarks) {
                    highestMarks = marks;
                    highestRow = rs.getRow();
                }
                else if (marks < lowestMarks) {
                    lowestMarks = marks;
                    lowestRow = rs.getRow();
                }
            }

            System.out.println("\nHighest Marks : ");
            rs.absolute(highestRow);
            printData(rs);

            System.out.println("\nLowest Marks : ");
            rs.absolute(lowestRow);
            printData(rs);


            System.out.println("\nMiddle Position Data : ");
            rs.last();
            int middle = rs.getRow() / 2;

            rs.absolute(middle);
            printData(rs);


        } catch (Exception e) {
            e.printStackTrace();
        }

    }


    private void printData(ResultSet rs) throws SQLException {
        System.out.println(rs.getInt("id")
                + " " + rs.getString("name")
                + " " + rs.getString("course")
                + " " + rs.getDouble("marks"));
    }


    static void main(String[] args) {
        new StudentResultNavigationSystem().checkAllNavigations();
    }

}
