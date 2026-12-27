package com.myjdbc.tasks.smartBankingSystem;

import java.sql.*;
import java.time.LocalDate;
import java.util.InputMismatchException;
import java.util.Scanner;

class CustomerDashboard {


    void handleCustomerOperations(Scanner sc, Customer customer) {

        try {

            while (true) {


                Connection con = DatabaseConnection.getCon();


                System.out.println("========= User Dashboard ==============");
                System.out.println("50 ⇒ Check Account Balance" + "\n51 ⇒ Deposit Amount" + "\n52 ⇒ Withdraw Amount" + "\n53 ⇒ Transfer Amount" + "\n54 ⇒ Mini Statement" + "\n55 ⇒ Change Pin" + "\n56 ⇒ Update Profile" + "\n57 ⇒ Close Account" + "\n58 ⇒ Logout");
                System.out.println("=======================================");

                System.out.println("Enter you choice for operations");
                int option = Integer.parseInt(sc.nextLine());

                switch (option) {
                    case 50 -> {
                        System.out.println("Total Balance : " + checkAccountBalance(customer.getAcno(), con));
                    }
                    case 51 -> {

                        System.out.println("Enter amount to deposit");
                        double amount = Double.parseDouble(sc.nextLine().strip());

                        depositAmount(customer.getAcno(), amount, con);
                    }
                    case 52 -> {
                        System.out.println("Enter your amount to withdraw");
                        double amount = Double.parseDouble(sc.nextLine().strip());

                        withdrawAmount(customer.getAcno(), amount, con);
                    }

                    case 53 -> {
                        System.out.println("Receiver Ac No [Whom You want send money]");
                        String receiverAc = sc.nextLine();

                        System.out.println("Enter amount to transfer to [ " + receiverAc + " ]");
                        double amount = Double.parseDouble(sc.nextLine().strip());

                        transferFund(customer.getAcno(), receiverAc, amount, con);
                    }

                    case 54 -> {
                        miniStatement(customer.getAcno(), con);
                    }

                    case 55 -> {
                        System.out.println("Enter your old pin : ");
                        int oldPin = Integer.parseInt(sc.nextLine().strip());

                        System.out.println("Enter your new pin : ");
                        int newPin = Integer.parseInt(sc.nextLine().strip());

                        System.out.println("Confirm your new pin : ");
                        int confirmNewPin = Integer.parseInt(sc.nextLine().strip());

                        if (newPin != confirmNewPin) {
                            throw new InputMismatchException("New Pin and Confirm New Pin Must Match");
                        }

                        changePin(customer.getAcno(), oldPin, newPin, con);
                    }
                    case 56 -> {
                        System.out.println("What do you want to update a) Mobile No, b) Email and c) Both)");
                        char ch = sc.nextLine().strip().toLowerCase().charAt(0);

                        String mobileno = null;
                        String email = null;
                        if (ch == 'a' || ch == 'c') {
                            System.out.println("Enter your new mobile number");
                            mobileno = sc.nextLine();
                        }

                        if (ch == 'b' || ch == 'c') {
                            System.out.println("Enter your new email");
                            email = sc.nextLine();
                        }

                        if (customer.getMobileno().equals(mobileno)) {
                            throw new InputMismatchException("Your old and new mobile number is same");
                        }

                        if (customer.getEmail().equals(email)) {
                            throw new InputMismatchException("Your old and new email is same");
                        }

                        updateCustomerProfile(customer.getId(), email, mobileno, con);
                    }
                    case 57 -> {
                        System.out.println("Enter your pin to request for close account");
                        int pin = Integer.parseInt(sc.nextLine().strip());

                        closeAccountByCustomer(con, customer.getAcno(), pin);
                    }
                    case 58 -> {
                        System.out.println("Thank You :)");
                        logoutCustomer(con, customer.getAcno());
                    }
                    default -> {
                        System.err.println("Please Enter A Valid Input For Customer Operations");
                    }
                }

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }


    private double checkAccountBalance(String acno, Connection con) throws SQLException {

        String balanceQuery = "SELECT balance FROM ACCOUNT WHERE acno = ?";

        PreparedStatement ps = con.prepareStatement(balanceQuery);
        ps.setString(1, acno);

        ResultSet rs = ps.executeQuery();
        rs.next();

        return rs.getDouble("balance");
    }

    private void depositAmount(String acno, double amount, Connection con) throws SQLException {

        if (amount <= 0) {
            throw new InputMismatchException("Amount must be greater than 0");
        }

        String transferId = getLastTransferId(con);
        double currentBalance = checkAccountBalance(acno, con);

        String txnId = insertIntoTransaction(transferId, "CREDIT", amount, acno, currentBalance, con);

        con.setAutoCommit(false);


        Savepoint savepoint = con.setSavepoint();
        String depositQuery = "UPDATE ACCOUNT SET balance = balance + ? WHERE acno = ?";

        PreparedStatement ps = con.prepareStatement(depositQuery);
        ps.setDouble(1, amount);
        ps.setString(2, acno);

        int rowCount = ps.executeUpdate();
        if (rowCount == 0) {
            con.rollback();
            throw new RuntimeException("Failed to deposit amount");
        }

        double newBalance = checkAccountBalance(acno, con);

        boolean isTxnUpdated = updateTransactionStatus(con, txnId, "SUCCESS", "", newBalance);
        if (isTxnUpdated) {
            con.commit();
            con.setAutoCommit(true);
        } else {
            con.rollback();
        }
    }

    private void withdrawAmount(String acno, double amount, Connection con) throws SQLException {


        String transferId = getLastTransferId(con);
        double currentBalance = checkAccountBalance(acno, con);

        String txnId = insertIntoTransaction(transferId, "DEBIT", amount, acno, currentBalance, con);


        if (amount > currentBalance) {
            updateTransactionStatus(con, txnId, "FAILED", "Insufficient Balance", currentBalance);
            throw new InputMismatchException("Insufficient Fund To Withdraw");
        }

        con.setAutoCommit(false);


        String withdrawQuery = "UPDATE ACCOUNT SET balance = balance - ? WHERE acno = ?";

        PreparedStatement ps = con.prepareStatement(withdrawQuery);
        ps.setDouble(1, amount);
        ps.setString(2, acno);

        int rowCount = ps.executeUpdate();
        if (rowCount == 0) {
            con.rollback();
            throw new RuntimeException("Failed to withdraw amount");
        }

        double newBalance = checkAccountBalance(acno, con);
        boolean isTxnUpdated = updateTransactionStatus(con, txnId, "SUCCESS", "", newBalance);

        if (isTxnUpdated) {
            con.commit();
            con.setAutoCommit(true);
        } else {
            con.rollback();
        }
    }

    private void transferFund(String senderAc, String receiverAc, double amount, Connection con) throws SQLException {


        String transferId = getLastTransferId(con);
        double currentBalanceSender = checkAccountBalance(senderAc, con);
        double currentBalanceReceiver = checkAccountBalance(receiverAc, con);

        String txnIdSender = insertIntoTransaction(transferId, "DEBIT", amount, senderAc, currentBalanceSender, con);
        String txnIdReceiver = insertIntoTransaction(transferId, "CREDIT", amount, receiverAc, currentBalanceReceiver, con);

        if (amount > currentBalanceSender) {
            updateTransactionStatus(
                    con, txnIdSender, "FAILED", "Insufficient Fund To Transfer", currentBalanceSender);
            throw new InputMismatchException("Insufficient Fund To Transfer");
        }

        con.setAutoCommit(false);

        String updateBalanceQuery = "UPDATE ACCOUNT SET balance = balance - ? WHERE acno = ?";

        PreparedStatement ps = con.prepareStatement(updateBalanceQuery);
        ps.setDouble(1, amount);
        ps.setString(2, senderAc);

        int rowCountDebit = ps.executeUpdate();
        if (rowCountDebit == 0) {
            con.rollback();
            throw new RuntimeException("Failed to debit amount from sender");
        }
        ps.setDouble(1, -amount);
        ps.setString(2, receiverAc);


        int rowCountCredit = ps.executeUpdate();
        if (rowCountCredit == 0) {
            con.rollback();
            throw new RuntimeException("Failed to credit amount into the receiver");
        }

        double senderBalance = checkAccountBalance(senderAc, con);
        double receiverBalance = checkAccountBalance(receiverAc, con);

        boolean senderUpdated = updateTransactionStatus(con, txnIdSender, "SUCCESS", "", senderBalance);
        boolean receiverUpdated = updateTransactionStatus(con, txnIdReceiver, "SUCCESS", "", receiverBalance);

        if (senderUpdated && receiverUpdated) {
            con.commit();
            con.setAutoCommit(true);
        } else {
            con.rollback();
        }
    }

    private void miniStatement(String acno, Connection con) throws SQLException {

        PreparedStatement ps = con.prepareStatement("SELECT * FROM  TRANSACTIONS  WHERE ACCOUNT = ? ORDER BY TRDATE DESC FETCH FIRST 10 ROW ONLY");
        ps.setString(1, acno);

        ResultSet rs = ps.executeQuery();

        boolean isFound = false;

        System.out.println("\n================ MINI STATEMENT =====================");
        while (rs.next()) {
            isFound = true;

            System.out.println(rs.getString("id") + " " + rs.getString("transferid") + " " + rs.getDate("trdate") + " " + rs.getString("trtype") + " " + rs.getDouble("amount"));

        }
        System.out.println("================ MINI STATEMENT END =====================\n");

        if (!isFound) {
            throw new RuntimeException("No Transactions Found for this account");
        }


    }

    private void changePin(String acno, int oldPin, int newPin, Connection con) throws SQLException {

        PreparedStatement ps = con.prepareStatement("UPDATE ACCOUNT SET pin = ? WHERE acno = ? AND pin = ?");

        ps.setInt(1, newPin);
        ps.setString(2, acno);
        ps.setInt(3, oldPin);

        int rowCount = ps.executeUpdate();

        if (rowCount == 0) {
            throw new RuntimeException("Failed to change your pin");
        }

        System.out.println("PIN CHANGED SUCCESSFULLY");

    }


    private void updateCustomerProfile(String custId, String email, String mobileno, Connection con) throws SQLException {

        if (email != null) {

            PreparedStatement ps = con.prepareStatement("UPDATE CUSTOMER  SET email = ? WHERE id = ?");
            ps.setString(1, email);
            ps.setString(2, custId);

            int emailUpdateCount = ps.executeUpdate();
            if (emailUpdateCount == 0) {
                throw new RuntimeException("Failed to update email");
            }
            System.out.println("Email updated successfully");
        }

        if (mobileno != null) {

            PreparedStatement ps = con.prepareStatement("UPDATE CUSTOMER  SET mobileno = ? WHERE id = ?");
            ps.setString(1, mobileno);
            ps.setString(2, custId);

            int mobilenoUpdateCount = ps.executeUpdate();
            if (mobilenoUpdateCount == 0) {
                throw new RuntimeException("Failed to update mobileno");
            }
            System.out.println("Mobile Number updated successfully");
        }

        System.out.println("Profile updated successfully");
    }


    private void closeAccountByCustomer(Connection con, String acno, int pin) throws SQLException {
        System.out.println("autocommit : " + con.getAutoCommit());
        PreparedStatement ps = con.prepareStatement("UPDATE ACCOUNT SET isClosed = true , isLoggedIn = false WHERE acno = ?");
        ps.setString(1, acno);

        int rowCount = ps.executeUpdate();

        if (rowCount == 0) {
            throw new RuntimeException("Can not close your account at this time");
        }

        BankEntryPoint.customer = null;
        System.out.println("Account Close Successfully");
        System.exit(0);
    }


    private void logoutCustomer(Connection con, String acno) throws SQLException {

        PreparedStatement ps = con.prepareStatement("UPDATE ACCOUNT SET isLoggedIn = false WHERE acno = ?");
        ps.setString(1, acno);

        int rowCount = ps.executeUpdate();

        if (rowCount == 0) {
            throw new RuntimeException("Can not logout");
        }

        BankEntryPoint.customer = null;
        System.out.println("Customer Logged Out Successfully");
        System.exit(0);

    }

    private String insertIntoTransaction(String transferId, String ttype, double amount, String acno, double finalbalance, Connection con) throws SQLException {

        String insertTransactionQuery = "INSERT INTO TRANSACTIONS VALUES(?, ?, ?, ?, ?, ?, ?, DEFAULT, DEFAULT)";

        String txnId = getLastTransactionId(con);
        PreparedStatement transactionPs = con.prepareStatement(insertTransactionQuery);
        transactionPs.setString(1, txnId);
        transactionPs.setString(2, transferId);
        transactionPs.setDate(3, Date.valueOf(LocalDate.now()));
        transactionPs.setString(4, ttype);
        transactionPs.setDouble(5, amount);
        transactionPs.setString(6, acno);
        transactionPs.setDouble(7, finalbalance);

        int txnRowCount = transactionPs.executeUpdate();

        if (txnRowCount == 0) {
            System.err.println(ttype + " Transaction Failed for acno : " + acno);
            con.rollback();
        } else {
            System.out.println("New Balance : " + acno + " : " + finalbalance);
        }
        return txnId;
    }

    // HELPER ONLY METHOd SO Dn't care
    private String getLastTransactionId(Connection con) throws SQLException {
        String extractIdQuery = "SELECT transaction_seq.nextval FROM DUAL";

        ResultSet rs = con.prepareStatement(extractIdQuery).executeQuery();
        rs.next();
        return "TXN" + rs.getInt(1);
    }

    private String getLastTransferId(Connection con) throws SQLException {
        String extractIdQuery = "SELECT transfer_seq.nextval FROM DUAL";

        ResultSet rs = con.prepareStatement(extractIdQuery).executeQuery();
        rs.next();

        return "TRANSFER" + rs.getLong(1);
    }


    private boolean updateTransactionStatus(Connection con, String txnId, String status, String reason, double balance)
            throws SQLException {
        PreparedStatement ps = con.prepareStatement(
                "UPDATE TRANSACTIONS  SET STATUS = ?, FAILUREREASON = ?, FINALBALANCE = ? WHERE ID = ?");
        ps.setString(1, status);
        ps.setString(2, reason);
        ps.setDouble(3, balance);
        ps.setString(4, txnId);

        int rowCount = ps.executeUpdate();
        return rowCount == 1;
    }


}
