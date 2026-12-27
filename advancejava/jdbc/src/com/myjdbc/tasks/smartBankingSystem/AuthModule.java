package com.myjdbc.tasks.smartBankingSystem;

import java.sql.*;
import java.util.InputMismatchException;

class AuthModule {


    void registerNewCustomer(String fullname, String dob, String mobileno, String email,
                             String address, String aadhaarno, String panno, String type, Double deposit, int pin) {

        String createCustomerQuery = "INSERT INTO CUSTOMER VALUES(?, ?, ?, ?, ?, ?, ?, ?)";
        String createAccountQuery = "INSERT INTO ACCOUNT VALUES(?, ?, ?, ?, ?, DEFAULT, DEFAULT, DEFAULT, DEFAULT)";


        try {


            Connection con = DatabaseConnection.getCon();
            con.setAutoCommit(false);

            String custId = getLasCustomerId(con);

            duplicateCheckForPanAndAadhaar(con, aadhaarno, panno);

            PreparedStatement customerPs = con.prepareStatement(createCustomerQuery);

            Savepoint savepoint = con.setSavepoint();

            customerPs.setString(1, custId);
            customerPs.setString(2, fullname);
            customerPs.setDate(3, Date.valueOf(dob));
            customerPs.setString(4, mobileno);
            customerPs.setString(5, email);
            customerPs.setString(6, address);
            customerPs.setString(7, aadhaarno);
            customerPs.setString(8, panno);

            int rowCount = customerPs.executeUpdate();

            if (rowCount == 0) {
                throw new RuntimeException("Failed to insert customer data");
            }

            System.out.println("Customer inserted into the database");
            System.out.println("KYC Completed ");


            PreparedStatement accountPs = con.prepareStatement(createAccountQuery);
            String acno = getLastAccountNo(con);

            accountPs.setString(1, acno);
            accountPs.setString(2, custId);
            accountPs.setString(3, type);
            accountPs.setDouble(4, deposit);
            accountPs.setInt(5, pin);

            int rowCountAccount = accountPs.executeUpdate();

            if (rowCountAccount == 1) {
                System.out.println("Your account opened successfully");
                System.out.println("CIF : " + custId);
                System.out.println("Use below information for login");
                System.out.println("A/C : " + acno);
                System.out.println("PIN : " + pin);
                con.commit();
                con.setAutoCommit(true);
            } else {
                con.rollback(savepoint);
                throw new RuntimeException("Failed to open your account");
            }


        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    private void duplicateCheckForPanAndAadhaar(Connection con, String aadhaarno, String panno)
            throws SQLException {

        String sqlQuery = "SELECT CASE\n" +
                "    WHEN EXISTS (SELECT 1 FROM CUSTOMER WHERE aadhaarno = ?) \n" +
                "        THEN 'Error: This Aadhaar Card already used.'\n" +
                "    WHEN EXISTS (SELECT 1 FROM CUSTOMER WHERE panno = ?) \n" +
                "        THEN 'Error: This Pan Card number already used.'\n" +
                "    ELSE 'OK'\n" +
                "END AS message\n" +
                "FROM DUAL;";

        PreparedStatement ps = con.prepareStatement(sqlQuery);
        ps.setString(1, aadhaarno);
        ps.setString(2, panno);

        ResultSet rs = ps.executeQuery();
        rs.next();
        String message = rs.getString(1);

        if (!message.equalsIgnoreCase("ok")) {
            throw new SQLException(message);
        }

    }

    private String getLasCustomerId(Connection con) throws SQLException {
        String extractIdQuery = "SELECT customer_seq.nextval FROM DUAL";
        ResultSet rs = con.prepareStatement(extractIdQuery).executeQuery();
        rs.next();

        return "CUST" + rs.getInt(1);
    }

    private String getLastAccountNo(Connection con) throws SQLException {
        String extractIdQuery = "SELECT account_seq.nextval FROM DUAL";


        ResultSet rs = con.prepareStatement(extractIdQuery).executeQuery();
        rs.next();

        return "SBI" + rs.getInt(1);
    }


    // Customer Login
    void loginCustomer(String acno, int pin) {
        System.out.println("Start Login Process");

        String findCustomerQuery = "SELECT a.*, c.* FROM ACCOUNT a JOIN CUSTOMER c ON a.cid = c.id " +
                "WHERE a.acno = ? AND a.ISCLOSED = false AND a.ISFREEZED = false";
        try {

            Connection con = DatabaseConnection.getCon();

            PreparedStatement ps = con.prepareStatement(findCustomerQuery);
            ps.setString(1, acno);

            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                throw new RuntimeException("Please enter a valid account number");
            }

            if (rs.getInt("pin") != pin) {
                throw new InputMismatchException("Wrong Pin! Please enter correct pin or change your pin");
            }

            PreparedStatement stmt = con.prepareStatement("UPDATE ACCOUNT SET ISLOGGEDIN = true WHERE acno = ?");
            stmt.setString(1, acno);
            int rowCount = stmt.executeUpdate();

            if (rowCount == 0) {
                throw new RuntimeException("Failed to log in");
            }

            BankEntryPoint.customer = new Customer(rs.getString("id"),
                    rs.getString("fullname"), rs.getString("acno"),
                    rs.getString("mobileno"), rs.getString("email")
                    , true);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


//    ADMIN AUTHENTICATION

    void loginAdmin(String username, String password) {

        String verifyAdminQuery = "UPDATE ADMIN SET isLoggedIn = true WHERE username = ? AND password = ?";

        try {
            Connection con = DatabaseConnection.getCon();

            PreparedStatement ps = con.prepareStatement(verifyAdminQuery);
            ps.setString(1, username);
            ps.setString(2, password);
            int rowCount = ps.executeUpdate();

            if (rowCount == 0) {
                throw new InputMismatchException("Incorrect username or password");
            }

            BankEntryPoint.admin = new Admin(username, true);

            System.out.println("Admin Login Successful");

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

}
