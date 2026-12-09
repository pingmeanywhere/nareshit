package com.projects.day6.employeeManagement;

import java.sql.*;
import java.util.ArrayList;
import java.util.Scanner;

public class OperationsOnEmployee {


    Connection con = DbConnection.getCon();
    Scanner sc = new Scanner(System.in);

    void insertEmployeeRecords() {
        System.out.println("Inserting 10 employee records in the table");
        ArrayList<Employee> list = new ArrayList<>();

        String insertEmployeeQuery = "INSERT INTO MYEMP VALUES(?, ?, ?, ?, ?, ?, ?)";
        try {

            PreparedStatement insertPs = con.prepareStatement(insertEmployeeQuery);

            while (list.size() < 1) {
                System.out.println("Enter id, name, dept, salary, age, city and join date : ");
                list.add(new Employee(
                        Integer.parseInt(sc.nextLine()),
                        sc.nextLine(),
                        sc.nextLine(),
                        Double.parseDouble(sc.nextLine()),
                        Integer.parseInt(sc.nextLine()),
                        sc.nextLine(),
                        sc.nextLine()
                ));
            }

//            ArrayList<Employee> filtered = list.stream().filter(e -> e.salary > 30000)
//                    .collect(Collectors.toCollection(ArrayList<Employee>::new));


            list.stream().filter(e -> e.salary > 30000).forEach(e -> {
                try {
                    insertPs.setInt(1, e.id);
                    insertPs.setString(2, e.name);
                    insertPs.setString(3, e.dept);
                    insertPs.setDouble(4, e.salary);
                    insertPs.setInt(5, e.age);
                    insertPs.setString(6, e.city);
                    insertPs.setDate(7, Date.valueOf(e.joindate));

                    int rowCount = insertPs.executeUpdate();
                    if (rowCount == 0) {
                        System.out.println("Employee not inserted");
                    } else {
                        System.out.println("Employee inserted successfully");
                    }
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            });

            System.out.println("Employees : \n" + list.getFirst());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    void showITEmployees() {
        String selectEmployeeQuery = "SELECT * FROM myemp";

        ArrayList<Employee> list = new ArrayList<>();
        try {

            PreparedStatement getEmployeePs = con.prepareStatement(selectEmployeeQuery);

            ResultSet rs = getEmployeePs.executeQuery();

            while (rs.next()) {
                list.add(new Employee(
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getDouble(4),
                        rs.getInt(5),
                        rs.getString(6),
                        rs.getString(7)
                ));
            }

            System.out.println("TOTAL EMPLOYEES \n");
            System.out.println(list);


            System.out.println("FILTERED EMPLOYEES \n");

            list.stream().filter(e -> e.dept.equalsIgnoreCase("IT"))
                    .forEach(System.out::println);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void main(String[] args) {
        OperationsOnEmployee ooe = new OperationsOnEmployee();
        ooe.showITEmployees();
    }
}
