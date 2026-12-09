package com.myjdbc.transactions;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Savepoint;
import java.util.Scanner;

public class AssignmentTransactionManagement {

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
            System.out.println("Creating connection with database successful");
        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }

    String debitSenderQuery = "UPDATE account SET balance = balance - ? WHERE accno = ?";
    String creditReceiverQuery = "UPDATE account SET balance = balance + ? WHERE accno = ?";

    void processTransfer() {

        System.out.println("Processsing the transfer");
        try {

            Connection con = getCon();

            System.out.println("Autocommit is : " + con.getAutoCommit());
            con.setAutoCommit(false);
            System.out.println("Autocommit is : " + con.getAutoCommit());


            System.out.println("Enter sender id (who is sending): ");
            int senderId = Integer.parseInt(sc.nextLine());

            System.out.println("Enter receiver id : (whom you want to send the amount)");
            int receiverId = Integer.parseInt(sc.nextLine());

            System.out.println("Enter amount to send by the sender : ");
            double senderAmount = Double.parseDouble(sc.nextLine());


            PreparedStatement debitPs = con.prepareStatement(debitSenderQuery);
            debitPs.setDouble(1, senderAmount);
            debitPs.setInt(2, senderId);


            int debitRowCount = debitPs.executeUpdate();

            if (debitRowCount == 0) {
                throw new RuntimeException("Unsuccessfull to debit from the sender side");
            }

            System.out.println("Debit successfull");

            Savepoint sp = con.setSavepoint();

            PreparedStatement creditPs = con.prepareStatement(creditReceiverQuery);

            creditPs.setDouble(1, senderAmount);
            creditPs.setInt(2, receiverId);

            int creditRowCount = creditPs.executeUpdate();

            if (creditRowCount == 0) {
                System.out.println("Critical error occured while sending the amount");
                System.out.println("Rolling back to the previous state");
                con.rollback(sp);
            }

            con.commit();

            System.out.println("Transfer Successful");
            System.out.println("Thank You!!!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void main(String[] args) {
        AssignmentTransactionManagement atm = new AssignmentTransactionManagement();
        atm.processTransfer();
    }
}
