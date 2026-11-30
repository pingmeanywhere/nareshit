package com.projects.employeeManagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

class EmployeeOperations {

    void addEmployee(int id, String name, int age, String department, double salary,
                     String email, Connection con) throws SQLException {
        PreparedStatement ps = con.prepareStatement("INSERT INTO employee_db VALUES (?, ?, ?, ?, ?, ?)");
        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setInt(3, age);
        ps.setString(4, department);
        ps.setDouble(5, salary);
        ps.setString(6, email);

        int rowCount = ps.executeUpdate();

        if (rowCount == 1) {
            System.out.println("Employee added in the database with id : " + id);
        } else {
            System.out.println("Unable to insert into the database");
        }
    }

    void viewAllEmployees(Connection con) throws SQLException {
        PreparedStatement ps = con.prepareStatement("SELECT * FROM employee_db");
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            printEmployee(rs);
        }
    }

    void searchEmployeeById(int id, Connection con) throws SQLException {
        PreparedStatement ps = con.prepareStatement("SELECT * FROM employee_db WHERE id=?");
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            printEmployee(rs);
        } else {
            System.out.println("Employee Not found with id : " + id);
        }
    }

    void updateEmployeeById(int id, Connection con, double salary, String department) throws SQLException {
        PreparedStatement ps = con.prepareStatement("UPDATE employee_db SET salary=? , department=? WHERE id=?");
        ps.setDouble(1, salary);
        ps.setString(2, department);
        ps.setInt(3, id);

        int rowCount = ps.executeUpdate();
        if (rowCount == 1) {
            System.out.println("Employee updated with id : " + id);
        } else {
            System.out.println("Unable to update employee");
        }
    }

    void deleteEmployeeById(int id, Connection con) throws SQLException {
        PreparedStatement ps = con.prepareStatement("DELETE FROM employee_db WHERE id=?");
        ps.setInt(1, id);
        int rowCount = ps.executeUpdate();

        if (rowCount == 1) {
            System.out.println("Employee delete successfully with id : " + id);
        } else {
            System.out.println("Employee Not found with id : " + id);
        }
    }

    void findHighestPaidEmployee(Connection con) throws SQLException {
        PreparedStatement ps = con.prepareStatement("SELECT * FROM employee_db ORDER BY salary DESC FETCH FIRST ROW ONLY");
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("Highest Paid Employee : ");
            printEmployee(rs);
        } else {
            System.out.println("Employee doesn't exists");
        }

    }


    // helper method to print employee
    private void printEmployee(ResultSet rs) throws SQLException {
        System.out.println(rs.getInt("id")
                + " " + rs.getString("name")
                + " " + rs.getString("age")
                + " " + rs.getString("department")
                + " " + rs.getString("salary")
                + " " + rs.getString("email"));
    }
}
