package com.myjdbc.transactions;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class IntroductionToTransaction {


    static String driver = "oracle.jdbc.OracleDriver";
    static String url = "jdbc:oracle:thin:@localhost:1521:FREE";
    static String user = "aquib";
    static String password = "aquib123";

    Connection getCon() {
        Connection con = null;
        try {
            Class.forName(driver);
            con = DriverManager.getConnection(url, user, password);
            System.out.println("Database Connection Created :)");
        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }


    String lockSeatQuery = "UPDATE TRAINSEATAVAILABILITY SET AVAILABLE_SEATS = AVAILABLE_SEATS - 1\n" +
            "WHERE TRAIN_ID = ? AND JOURNEY_DATE = ? AND CLASS = ? AND AVAILABLE_SEATS > 0;";
    String insertBookingQuery = "INSERT INTO BOOKINGDETAILS VALUES(?, ?, ?, ?, ?);";
    String getPaymentQuery = "SELECT PAYMENT_STATUS FROM CUSTOMERPAYMENT WHERE  CUSTOMER_ID = ?";

    String confirmBookingQuery = "UPDATE BOOKINGDETAILS SET STATUS = 'CONFIRMED' WHERE  BOOKING_ID = ?";

    void bookTicket() {
        System.out.println("Implementing transaction management");

        try {
            Connection con = getCon();
            System.out.println("AutoCommit is : " + con.getAutoCommit());
            con.setAutoCommit(false); // disable auto commit
            System.out.println("AutoCommit is : " + con.getAutoCommit());

            // Locking the seat here
            PreparedStatement pstmt1 = con.prepareStatement(lockSeatQuery);

            pstmt1.setString(1, "12345");
            pstmt1.setString(2, "2024-10-10");
            pstmt1.setString(3, "SLEEPER");

            int lockRowCount = pstmt1.executeUpdate();

            if (lockRowCount == 0) {
                throw new RuntimeException("Failed to lock the seat!!!");
            }

            con.setSavepoint();

            System.out.println("Seat Locked Successfully!!! Waiting for the payment confirmation...");
//            con.commit();
//            con.close();


            System.out.println("Checking if payment is done or not");

            PreparedStatement pstmt2 = con.prepareStatement(insertBookingQuery);

            pstmt2.setString(1, "B101");
            pstmt2.setString(2, "12345");
            pstmt2.setString(3, "C123");
            pstmt2.setInt(4, 15);
            pstmt2.setString(5, "PAYMENT PENDING");

            int bookRowCount = pstmt2.executeUpdate();

            if (bookRowCount == 0) {
                throw new RuntimeException("Failed to book ticket");
            }

            System.out.println("Checking for payment ...");


            PreparedStatement pstmt3 = con.prepareStatement(getPaymentQuery);
            pstmt3.setString(1, "C120");

            ResultSet rs = pstmt3.executeQuery();

            if (!rs.next()) {
                System.out.println("Payment record not found");
            }

            String paymentStatus = rs.getString(1);
            System.out.println("paymentStatus : " +  paymentStatus);
            if (paymentStatus.equalsIgnoreCase("SUCCESS")) {
                PreparedStatement pstmt4 = con.prepareStatement(confirmBookingQuery);
                pstmt4.setString(1, "B101");
                int confirmBookRowCount = pstmt4.executeUpdate();

                if (confirmBookRowCount == 0) {
                    throw new RuntimeException("Critical Error Occured");
                }

                System.out.println("Seat Confirmed");
                System.out.println("Booking Done");
                con.commit();
            } else {
                System.out.println("Transaction Failed");
                System.out.println("Rolling back to the last save");
                con.rollback();
            }


        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    static void main(String[] args) {
        IntroductionToTransaction itt = new IntroductionToTransaction();

        itt.bookTicket();
    }
}
