package com.myjdbc.tasks.smartBankingSystem;

import java.util.Scanner;

public class BankEntryPoint {

    Scanner sc = new Scanner(System.in);

    static Customer customer = null;
    static Admin admin = null;


    void continueWithBanking() {

        System.out.println("Welcome to CLI Smart Banking\n");
        try {

            AuthModule authModule = new AuthModule();
            while (true) {
                if (customer == null && admin == null) {
                    System.out.println("==========================="
                            + "\n1 ⇒ New Customer"
                            + "\n2 ⇒ Customer Login"
                            + "\n3 ⇒ Admin Login"
                            + "\n4 ⇒ Exit"
                            + "\n===========================");
                    System.out.println("\nEnter you choice below : ");
                }

                int choice = Integer.parseInt(sc.nextLine().strip());

                switch (choice) {
                    case 1 -> {
                        if (customer != null && customer.isLoggedIn()) {
                            System.out.println("You are already logged in");
                            break;
                        }
                        System.out.println("Enter you full name [Only English Letters]");
                        String fullname = sc.nextLine().strip();

                        System.out.println("Enter you date of birth [yyyy-mm-dd]");
                        String dob = sc.nextLine().strip();

                        System.out.println("Enter you mobile number [10 digits]");
                        String mobileno = sc.nextLine().strip();

                        System.out.println("Enter you email id");
                        String email = sc.nextLine().strip();

                        System.out.println("Enter you full address");
                        String address = sc.nextLine().strip();

                        System.out.println("Enter you aadhaar card number");
                        String aadhaarno = sc.nextLine().strip();

                        System.out.println("Enter you pan card no");
                        String panno = sc.nextLine().strip();

                    /*
                        Aquib Jawed
                        2002-11-07
                        9988998899
                        aquib@gmail.com
                        123 MG Road, New Delhi
                        123456789013
                        ABCDE1234G

                     */


                        HelperMethods.validateRegisterInput(fullname, mobileno, email, aadhaarno, panno);


                        System.out.println("Enter account type [1 ⇒ 'Savings'  2 ⇒ 'Current']");

                        String type = "Savings";

                        int typeChoice = Integer.parseInt(sc.nextLine().strip());
                        if (typeChoice == 2) {
                            type = "Current";
                        }
                        System.out.println("Enter your initial deposit amount");
                        double deposit = Double.parseDouble(sc.nextLine().strip());

                        System.out.println("Enter your 6 digit pin for login");
                        int pin = Integer.parseInt(sc.nextLine().strip());

                        authModule.registerNewCustomer(
                                fullname, dob, mobileno, email, address, aadhaarno, panno, type, deposit, pin);
                        System.out.println("Thank You");

                    }
                    case 2 -> {
                        if (customer == null) {

                            System.out.println("Enter your account no [SBI1001]");
                            String acno = sc.nextLine().strip();

                            System.out.println("Enter you security pin ");
                            int pin = Integer.parseInt(sc.nextLine().strip());

                            authModule.loginCustomer(acno, pin);
                            System.out.println("Logged In Successfully");
                        }
                        if (customer != null && customer.isLoggedIn()) {
                            customer.display();
                            CustomerDashboard customerDashboard = new CustomerDashboard();
                            customerDashboard.handleCustomerOperations(sc, customer);
                        }


                    }
                    case 3 -> {
                        if (admin == null) {

                            System.out.println("Enter admin username [username]");
                            String username = sc.nextLine().strip();

                            System.out.println("Enter admin password [password]");
                            String password = sc.nextLine().strip();

                            authModule.loginAdmin(username, password);

                        }
                        if (admin != null && admin.isLoggedIn()) {
                            admin.display();
                            AdminDashboard adminDashboard = new AdminDashboard();
                            adminDashboard.handleAdminOperations(sc, admin);
                        }
                    }
                    case 4 -> {
                        System.out.println("Thank You For Using Our Smart Banking Service");
                        System.exit(0);
                    }
                    default -> {
                        System.out.println("Invalid Choice");
                    }
                }
            }


        } catch (Exception e) {
            System.out.println("ERROR MESSAGE : " + e.getMessage());
            e.printStackTrace();
        }

    }

    static void main(String[] args) {
        BankEntryPoint bep = new BankEntryPoint();
        bep.continueWithBanking();

    }
}
