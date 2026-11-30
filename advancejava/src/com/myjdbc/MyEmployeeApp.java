package com.myjdbc;

import java.sql.*;
import java.util.InputMismatchException;
import java.util.Scanner;

public class MyEmployeeApp {

    static String url = "jdbc:oracle:thin:@localhost:1521:FREE";
    static String user = "aquib";
    static String password = "aquib123";
    static String driver = "oracle.jdbc.OracleDriver";

    Scanner sc = new Scanner(System.in);

    // This method is just for creating a Connection object and return it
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

    public void getAllEmployees() {

        try {


            Connection con = MyEmployeeApp.getCon();

            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery("SELECT * FROM EMPLOYEE");

            System.out.println("DATE STORED IN RESULT SET");


            while (rs.next()) {
                System.out.println(rs.getString("EID") + " | " + rs.getString(2) + " | " + rs.getString(3) + " | " + rs.getInt(4) + " | " + rs.getString(5));
            }
            con.close();


        } catch (Exception e) {
            e.printStackTrace();
        }

    }


    public void createEmployee() {

        try {

            Connection con = MyEmployeeApp.getCon();
            Statement stmt = con.createStatement();

            System.out.println("Enter id, firstname, lastname, salary and address to insert");

            System.out.println("Enter eid : ");
            String eid = sc.nextLine();

            System.out.println("Enter first name : ");
            String efname = sc.nextLine();

            System.out.println("Enter last name : ");
            String elanme = sc.nextLine();

            System.out.println("Enter salary : ");
            int esal = Integer.parseInt(sc.nextLine());

            System.out.println("Enter address : ");
            String eaddress = sc.nextLine();

            int result = stmt.executeUpdate("INSERT INTO EMPLOYEE VALUES('" + eid + "', '" + efname + "', '" + elanme + "'," + esal + " , '" + eaddress + "')");

            if (result == 1) {

                System.out.println("recored inserted in the table");
                System.out.println("Do you want to view the table : Y/N");

                char choice = sc.next().charAt(0);

                switch (choice) {
                    case 'y', 'Y' -> new MyEmployeeApp().getAllEmployees();
                    case 'n', 'N' -> System.out.println("Thank you for inserting the data!!!");
                    default -> System.out.println("Invalid choice");
                }

            } else {
                throw new Exception("Data not inserted in the table");
            }


        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("Duplicate eid is NOT ALLOWED for employee");
            createEmployee();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void updateEmployeeSalaryById() {
        try {

            Connection con = MyEmployeeApp.getCon();
            Statement stmt = con.createStatement();

            System.out.println("Enter data to update employee slary");

            System.out.println("Enter employee id");
            String eid = sc.nextLine();

            System.out.println("Enter the new salary");
            int esal = Integer.parseInt(sc.nextLine().strip());

            int result = stmt.executeUpdate("UPDATE EMPLOYEE SET esal=" + esal + " WHERE eid = '" + eid + "'");

            if (result == 1) {

                System.out.println("Salary update successfully for employee : " + eid);
                System.out.println("do you want to view the data : Y/N");

                char choice = sc.next().charAt(0);

                switch (choice) {
                    case 'y', 'Y' -> new MyEmployeeApp().getAllEmployees();
                    case 'n', 'N' -> System.out.println("Thank you for inserting the data!!!");
                    default -> System.out.println("Invalid choice");
                }
            } else {
                throw new InputMismatchException("Employee not found with this id : " + eid);
            }


        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void getEmployeeById() {
        try {

            Connection con = MyEmployeeApp.getCon();
            Statement stmt = con.createStatement();

            System.out.println("Get employee by eie");

            System.out.println("Enter employee id");
            String eid = sc.nextLine();
            ResultSet rs = stmt.executeQuery("SELECT * FROM EMPLOYEE WHERE eid = '" + eid + "'");

            if (rs.next()) {
                System.out.println(rs.getString("EID") + " | " + rs.getString(2) + " | " + rs.getString(3) + " | " + rs.getInt(4) + " | " + rs.getString(5));
            } else {
                System.out.println("Employee doesn't exists with id : " + eid);
            }
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void deleteEmployeeById() {
        try {

            Connection con = MyEmployeeApp.getCon();
            Statement stmt = con.createStatement();

            System.out.println("Delete employee by eid");

            System.out.println("Enter employee id to be deleted");
            String eid = sc.nextLine();

            int result = stmt.executeUpdate("DELETE FROM EMPLOYEE WHERE eid = '" + eid + "'");

            if (result == 1) {
                System.out.println("Employee deleted successfully with id : " + eid);

            } else {
                System.out.println("Employee doesn't exists with eid : " + eid);
            }

            con.close();


        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {

        new MyEmployeeApp().getEmployeeById();

    }
}
