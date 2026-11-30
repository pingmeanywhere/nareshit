package com.projects.employeeManagement;

import java.sql.Connection;
import java.util.Scanner;

public class EmployeeManagementSystem {
    Scanner sc = new Scanner(System.in);

    void employeeManager() {
        try {
            Connection con = DbConnection.getConn();
            while (true) {
                System.out.println("\nEnter you choices \n" + "1) Add Employee \n" + "2) View All Employees \n" + "3) Search Employee By Id \n" + "4) Update Employee By Id \n" + "5) Delete Employee By Id \n" + "6) Highest Paid Employee \n" + "7) Find Employee By department \n" + "8) Exit");
                System.out.println("Enter you choice here : ");
                int choice = Integer.parseInt(sc.nextLine().strip());
                switch (choice) {
                    case 1 -> {
                        System.out.println("Enter your id : ");
                        int id = Integer.parseInt(sc.nextLine().strip());

                        System.out.println("Enter you name : ");
                        String name = sc.nextLine();

                        System.out.println("Enter your age : ");
                        int age = Integer.parseInt(sc.nextLine().strip());

                        System.out.println("Enter you department : ");
                        String department = sc.nextLine();

                        System.out.println("Enter you salary : ");
                        double salary = Double.parseDouble(sc.nextLine().strip());

                        System.out.println("Enter you email : ");
                        String email = sc.nextLine();

                        new EmployeeOperations().addEmployee(id, name, age, department, salary, email, con);
                    }
                    case 2 -> {
                        System.out.println("Showing all the employees here : \n");
                        new EmployeeOperations().viewAllEmployees(con);
                    }
                    case 3 -> {
                        System.out.println("Search employee by id");
                        System.out.println("Enter employee id");
                        int id = Integer.parseInt(sc.nextLine().strip());

                        new EmployeeOperations().searchEmployeeById(id, con);
                    }

                    case 4 -> {
                        System.out.println("Enter employee id");
                        int id = Integer.parseInt(sc.nextLine().strip());

                        System.out.println("Enter new salary : ");
                        double salary = Double.parseDouble(sc.nextLine().strip());

                        System.out.println("Enter new department : ");
                        String department = sc.nextLine();

                        new EmployeeOperations().updateEmployeeById(id, con, salary, department);
                    }
                    case 5 -> {
                        System.out.println("Enter employee id");
                        int id = Integer.parseInt(sc.nextLine().strip());
                        new EmployeeOperations().deleteEmployeeById(id, con);
                    }
                    case 6 -> {
                        new EmployeeOperations().findHighestPaidEmployee(con);
                    }
                    case 8 -> {
                        System.out.println("Thank you for your service");
                        System.exit(0);
                    }
                    default -> {
                        System.out.println("Wrong choice");
                    }
                }
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    static void main(String[] args) {
        new EmployeeManagementSystem().employeeManager();
    }
}
