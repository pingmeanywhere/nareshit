package com.myjdbc.tasks.smartBankingSystem;

import java.sql.*;
import java.util.Scanner;

class AdminDashboard {


    void handleAdminOperations(Scanner sc, Admin admin) {

        try {

            while (true) {

                Connection con = DatabaseConnection.getCon();

                System.out.println("\n\n========= Admin Dashboard ===========");
                System.out.println("101 ⇒ View All Customers" + "\n102 ⇒ Search Customer" + "\n103 ⇒ View All Accounts" + "\n104 ⇒ View All Transactions" + "\n105 ⇒ Search Transaction" + "\n106 ⇒ Freeze Account" + "\n107 ⇒ Unfreeze Account" + "\n108 ⇒ Close Customer Account" + "\n109 ⇒ Daily Transaction Summary" + "\n110 ⇒ Logout Admin");
                System.out.println("======================================");

                System.out.println("Enter choice for admin operations");
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 101 -> {
                        searchAllCustomers(con);
                    }
                    case 102 -> {

                        System.out.println("Search customer with\na ⇒ Customer Id \nb ⇒ Account Number \nc ⇒ Mobile No" + "\nd ⇒ Pan no \ne ⇒ cancel process");
                        char option = sc.nextLine().strip().toLowerCase().charAt(0);

                        String sqlQuery = null;
                        String fieldname = "";

                        switch (option) {
                            case 'a' -> {
                                sqlQuery = "SELECT c.*, a.* FROM ACCOUNT a JOIN CUSTOMER c ON a.cid = c.id WHERE  ID = ?";
                                fieldname = "Customer ID";
                            }
                            case 'b' -> {
                                sqlQuery = "SELECT c.*, a.* FROM ACCOUNT a JOIN CUSTOMER c ON a.cid = c.id WHERE acno = ?";
                                fieldname = "Account No";
                            }
                            case 'c' -> {
                                sqlQuery = "SELECT c.*, a.* FROM ACCOUNT a JOIN CUSTOMER c ON a.cid = c.id WHERE  mobileno = ?";
                                fieldname = "Mobile No";
                            }
                            case 'd' -> {
                                sqlQuery = "SELECT c.*, a.* FROM ACCOUNT a JOIN CUSTOMER c ON a.cid = c.id WHERE  panno = ?";
                                fieldname = "Pan No";
                            }
                            case '3' -> {
                                break;
                            }
                        }

                        if (sqlQuery != null) {
                            System.out.println("Enter your " + fieldname + " here ");
                            String value = sc.nextLine().strip();
                            searchCustomer(con, sqlQuery, value);
                        }
                    }
                    case 103 -> {
                        viewAllAccounts(con);
                    }
                    case 104 -> {
                        viewAllTransactions(con);
                    }
                    case 105 -> {
                        System.out.println("Enter account number");
                        String account = sc.nextLine().strip();

                        searchTransaction(con, account);
                    }
                    case 106 -> {
                        System.out.println("Enter account no to freeze");
                        String acno = sc.nextLine().strip();
                        freezeAccount(con, acno);
                    }
                    case 107 -> {
                        System.out.println("Enter account no to un freeze");
                        String acno = sc.nextLine().strip();
                        unFreezeAccount(con, acno);
                    }
                    case 108 -> {
                        System.out.println("Enter account no to close");
                        String acno = sc.nextLine().strip();
                        closeCustomerAccount(con, acno);
                    }
                    case 109 -> {
                        dailyTransactionSummary(con);
                    }
                    case 110 -> {
                        adminLogout(con, admin);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }


    private void searchAllCustomers(Connection con) throws SQLException {

        ResultSet rs = con.createStatement().executeQuery("SELECT * FROM CUSTOMER");

        System.out.println("============= ALL CUSTOMERS ===============");
        while (rs.next()) {
            System.out.println(rs.getString("id") + " " + rs.getString("fullname") + " " + rs.getDate("dob").toLocalDate() + " " + rs.getString("mobileno") + " " + rs.getString("email") + " " + rs.getString("address"));
        }
        System.out.println("============= ============= ===============");

    }

    private void searchCustomer(Connection con, String sqlQuery, String value) throws SQLException {

        PreparedStatement ps = con.prepareStatement(sqlQuery);
        ps.setString(1, value);

        ResultSet rs = ps.executeQuery();

        if (!rs.next()) {
            System.out.println("Enter a valid input");
        }

        System.out.println("============= SEARCHED CUSTOMER ==================");
        System.out.println(rs.getString("id")
                + " " + rs.getString("fullname")
                + " " + rs.getDate("dob").toLocalDate()
                + " " + rs.getString("mobileno")
                + " " + rs.getString("panno")
                + " " + rs.getString("acno")
                + " " + rs.getString("balance")
        );
        System.out.println("=================== END LINE ======================");
    }

    private void viewAllAccounts(Connection con) throws SQLException {
        ResultSet rs = con.createStatement().executeQuery("SELECT * FROM ACCOUNT");

        System.out.println("============= ALL ACCOUNTS ===============");
        while (rs.next()) {
            System.out.println(rs.getString("acno") + " " + rs.getString("cid") + " " + rs.getString("actype") + " " + rs.getDouble("balance") + " " + rs.getDate("createdat"));
        }
        System.out.println("============= ============= ===============");
    }

    private void viewAllTransactions(Connection con) throws SQLException {
        ResultSet rs = con.createStatement().executeQuery("SELECT * FROM TRANSACTIONS");

        System.out.println("============= ALL TRANSACTIONS ===============");
        while (rs.next()) {
            System.out.println(rs.getString("id") + " " + rs.getString("transferid") + " " + rs.getString("account") + " " + rs.getDate("trdate").toLocalDate() + " " + rs.getString("trtype") + " " + rs.getDouble("amount") + " " + rs.getDouble("finalbalance"));
        }
        System.out.println("============= ============= ===============");
    }

    private void freezeAccount(Connection con, String acno) throws SQLException {
        PreparedStatement ps = con.prepareStatement("UPDATE ACCOUNT SET ISFREEZED  = TRUE, ISLOGGEDIN = FALSE WHERE acno = ?");
        ps.setString(1, acno);
        int rowCount = ps.executeUpdate();

        if (rowCount == 0) {
            System.out.println("Account Not Found Or Account is already freezed");
        }

        System.out.println("SUCCESSFULLY FREEZED ACCOUNT");
    }

    private void unFreezeAccount(Connection con, String acno) throws SQLException {
        PreparedStatement ps = con.prepareStatement("UPDATE ACCOUNT SET ISFREEZED  = FALSE WHERE acno = ?");
        ps.setString(1, acno);

        int rowCount = ps.executeUpdate();

        if (rowCount == 0) {
            System.err.println("Account Not Found Or Account is already un freezed");
        } else {
            System.out.println("SUCCESSFULLY UNFREEZED ACCOUNT");
        }

    }

    private void searchTransaction(Connection con, String account) throws SQLException {
        PreparedStatement ps = con.prepareStatement("SELECT * FROM TRANSACTIONS WHERE ACCOUNT = ?");
        ps.setString(1, account);

        ResultSet rs = ps.executeQuery();

        boolean isTransactionFound = false;

        System.out.println("========= TRANSACTION OF ACCOUNT ===========");
        while (rs.next()) {
            isTransactionFound = true;

            System.out.println(rs.getString("id")
                    + " " + rs.getString("account")
                    + " " + rs.getString("trtype")
                    + " " + rs.getDouble("amount")
                    + " " + rs.getDouble("finalbalance")
            );

        }
        if (!isTransactionFound) {
            System.err.println("Transactions Not Available For This Account");
        }
        System.out.println("============= ============= ===============");

    }

    private void closeCustomerAccount(Connection con, String acno) throws SQLException {

        PreparedStatement ps = con.prepareStatement("DELETE FROM ACCOUNT WHERE acno = ? AND ISCLOSED = true");

        ps.setString(1, acno);

        int rowCount = ps.executeUpdate();
        if (rowCount == 0) {
            System.err.println("Can not close this account");
        } else {

            System.out.println("Account Closure Successful");
        }

    }

    private void dailyTransactionSummary(Connection con) throws SQLException {

        CallableStatement cs = con.prepareCall("{call dailyTransaction(?, ?, ?, ?)}");
        cs.registerOutParameter(1, Types.NUMERIC);
        cs.registerOutParameter(2, Types.DOUBLE);
        cs.registerOutParameter(3, Types.DOUBLE);
        cs.registerOutParameter(4, Types.DOUBLE);
        cs.execute();


        System.out.println("============= DAILY TRANSACTION SUMMARY ===============");

        System.out.println("\nTotal Number : " + cs.getInt(1)
                + "\nTotal Amount : " + cs.getDouble(2)
                + "\nCredit Amount : " + cs.getDouble(3)
                + "\nDebit Amount : " + cs.getDouble(4)
        );

        System.out.println("============= ============= ===============");


    }

    private void adminLogout(Connection con, Admin admin) throws SQLException {
        PreparedStatement ps = con.prepareStatement("UPDATE ADMIN SET isloggedin = false WHERE username = ?");
        ps.setString(1, admin.getUsername());

        int rowCount = ps.executeUpdate();
        if (rowCount == 0) {
            System.err.println("Failed to logged you out");
        }

        BankEntryPoint.admin = null;
        System.out.println("Logged Out Successfully");
        System.exit(0);
    }

}
