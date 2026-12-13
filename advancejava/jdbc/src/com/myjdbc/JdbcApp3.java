package com.myjdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class JdbcApp3 {


    static String driver = "oracle.jdbc.OracleDriver";
    static String url = "jdbc:oracle:thin:@localhost:1521:FREE";
    static String user = "aquib";
    static String password = "aquib123";

    static Connection getCon() {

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

    public void patientOperations() {

        try {

            Connection con = JdbcApp3.getCon();

            PreparedStatement pstmt1 = con.prepareStatement("INSERT INTO PATIENT VALUES(?, ?, ?, ?)");
            PreparedStatement pstmt2 = con.prepareStatement("SELECT * FROM PATIENT");
            PreparedStatement pstmt3 = con.prepareStatement("SELECT * FROM PATIENT WHERE pid = ?");
            PreparedStatement pstmt4 = con.prepareStatement("UPDATE PATIENT SET age=? WHERE pid= ?");
            PreparedStatement pstmt5 = con.prepareStatement("DELETE FROM PATIENT WHERE pid = ?");

            while (true) {
                System.out.println("\n\n 1) Add patient data \n 2) View patient data \n" + " 3) Reterive patient data \n 4) Update patient data \n" + " 5) Delete patient data \n 6) Exit");
                int choice = Integer.parseInt(sc.nextLine().strip());

                switch (choice) {
                    case 1 -> {
                        System.out.println("Insert patient data");

                        System.out.println("Enter pid");
                        String pid1 = sc.nextLine();

                        System.out.println("Enter pname");
                        String pname1 = sc.nextLine();

                        System.out.println("Enter age");
                        int age = Integer.parseInt(sc.nextLine());

                        System.out.println("Enter contact");
                        long pcontact = Long.parseLong(sc.nextLine());

                        pstmt1.setString(1, pid1);
                        pstmt1.setString(2, pname1);
                        pstmt1.setInt(3, age);
                        pstmt1.setLong(4, pcontact);

                        int rowCount = pstmt1.executeUpdate();

                        if (rowCount == 1) {
                            System.out.println("Patient data inserted with id : " + pid1);
                        } else {
                            System.out.println("Unable to insert patient data");
                        }
                    }

                    case 2 -> {
                        System.out.println("View Patient data");

                        ResultSet rs = pstmt2.executeQuery();

                        while (rs.next()) {
                            System.out.println(rs.getString(1) + " " + rs.getString(2) + " " + rs.getInt(3) + " " + rs.getLong(4));
                        }
                    }

                    case 3 -> {
                        System.out.println("Reterive patient data");
                        System.out.println("Enter your patient id");

                        String pid = sc.nextLine();

                        pstmt3.setString(1, pid);

                        ResultSet rs = pstmt3.executeQuery();

                        if (rs.next()) {

                            System.out.println(rs.getString(1) + " " + rs.getString(2) + " " + rs.getInt(3) + " " + rs.getLong(4));

                        } else {
                            System.out.println("Patient not found with id : " + pid);
                        }

                    }

                    case 4 -> {
                        System.out.println("Update Patient data");
                        System.out.println("Enter the id of patient : ");
                        String pid = sc.nextLine();

                        System.out.println("Enter the new age of patient : ");
                        int age = Integer.parseInt(sc.nextLine());

                        pstmt4.setInt(1, age);
                        pstmt4.setString(2, pid);

                        int rowCount = pstmt4.executeUpdate();

                        if (rowCount == 1) {
                            System.out.println("Patient id : " + pid + " age updated");
                        } else {
                            System.out.println("Failed to update the age of given patient");
                        }

                    }
                    case 5 -> {
                        System.out.println("Delete patient data");
                        System.out.println("Enter the patient id to delete : ");

                        String pid = sc.nextLine();

                        pstmt5.setString(1, pid);

                        int rowCount = pstmt5.executeUpdate();

                        if (rowCount == 1) {
                            System.out.println("Patient id : " + pid + " deleted successfully");
                        } else {
                            System.out.println("SORRY!!! Patient not found with id : " + pid);
                        }

                    }

                    case 6 -> {
                        System.out.println("Thank You For Time!!!");
                        System.exit(0);
                    }
                }

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        JdbcApp3 obj = new JdbcApp3();
        obj.patientOperations();
    }
}
