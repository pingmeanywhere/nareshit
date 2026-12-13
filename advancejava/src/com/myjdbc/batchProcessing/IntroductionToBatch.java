package com.myjdbc.batchProcessing;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.Scanner;

public class IntroductionToBatch {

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

        System.out.println("Implementing batch processing");
        try {

            Connection con = getCon();

            Statement stmt = con.createStatement();

            System.out.println("Enter number of sql queries");


            int num = Integer.parseInt(sc.nextLine());

            for (int i = 0; i < num; i++) {
                System.out.println("Enter your " + (i + 1) + " number query : ");

                String query = sc.nextLine();

                stmt.addBatch(query);
                System.out.println("Query added : " + (i + 1));
            }

            int[] result = stmt.executeBatch();
            stmt.clearBatch();

            System.out.println("Batch executed successfully");
            int count = 1;
            for (int i : result) {
                System.out.println("Query " + count + " Result : " + i);
                count++;
            }


        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void main(String[] args) {
        IntroductionToBatch itb = new IntroductionToBatch();
        itb.method1();
    }
}
