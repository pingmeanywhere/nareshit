package com.myjdbc.batchProcessing;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class TaskForBatchProcessing {

    static String driver = "oracle.jdbc.OracleDriver";
    static String url = "jdbc:oracle:thin:@localhost:1521:FREE";
    static String user = "aquib";
    static String password = "aquib123";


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

    Scanner sc = new Scanner(System.in);


    void method1() {

        System.out.println("Implementing batch processing with prepared statement");
        try {

            Connection con = getCon();

            System.out.println("Enter you sql format for prepared statement");

            String formatQuery = sc.nextLine();

            PreparedStatement ps = con.prepareStatement(formatQuery);

            for (int i = 0; i < 3; i++) {
                System.out.println((i + 1) + " Query : ");
                System.out.println("Enter id : ");
                int id = Integer.parseInt(sc.nextLine());
                ps.setInt(1, id);

                System.out.println("Enter name");
                String name = sc.nextLine();
                ps.setString(2, name);
                ps.addBatch();
            }

            int[] result = ps.executeBatch();
            ps.clearBatch();

            System.out.println("Batch executed");

            for (int i : result) {
                System.out.println(" =========" + i + " ==============");
            }


        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    static void main(String[] args) {
        TaskForBatchProcessing tfbp = new TaskForBatchProcessing();
        tfbp.method1();
    }
}
