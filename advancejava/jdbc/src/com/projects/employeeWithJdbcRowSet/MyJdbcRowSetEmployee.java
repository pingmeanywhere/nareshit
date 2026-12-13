package com.projects.employeeWithJdbcRowSet;

import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.JdbcRowSet;
import javax.sql.rowset.RowSetFactory;
import javax.sql.rowset.RowSetProvider;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;

public class MyJdbcRowSetEmployee {

    String url = "jdbc:oracle:thin:@localhost:1521:FREE";
    String user = "aquib";
    String password = "aquib123";
    Scanner sc = new Scanner(System.in);

    void viewAllEmployees() {
        try {

            RowSetFactory rsf = RowSetProvider.newFactory();

            JdbcRowSet jrs = rsf.createJdbcRowSet();

            jrs.setUrl(url);
            jrs.setUsername(user);
            jrs.setPassword(password);

            jrs.setCommand("SELECT * FROM EMPLOYEE");
            jrs.execute();

            while (jrs.next()) {
                System.out.println(jrs.getString("eid") + " : " + jrs.getString("efname"));
            }


        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void viewAllEmployeeByCachedRowSet() {

        System.out.println("Implementing cached row set");
        try {

            System.out.println("Enter employee id : ");
            String id = sc.nextLine().strip();
            System.out.println("Enter new salary : ");
            double salary = Double.parseDouble(sc.nextLine().strip());

            RowSetFactory rsf = RowSetProvider.newFactory();

            CachedRowSet crs = rsf.createCachedRowSet();

            // Taking connnection just to synch the changes in the cached row set to databse
            Connection con = DriverManager.getConnection(url, user, password);
            con.setAutoCommit(false);

            crs.setUrl(url);
            crs.setUsername(user);
            crs.setPassword(password);

            crs.setCommand("SELECT * FROM EMPLOYEE WHERE eid=" + id);
            crs.execute(con);


            if (crs.next()) {
                crs.updateDouble("esal", salary);
                crs.updateRow();
                crs.acceptChanges(con);
            } else {
                System.out.println("Employee not found with id : " + id);
            }


            System.out.println("do you want to see the updated result y/n");
            char choice = sc.next().charAt(0);
            switch (choice) {
                case 'y' -> {
                    System.out.println(crs.getString("eid") + " : "
                            + crs.getString("efname") + " : " + crs.getDouble("esal"));
                }
                case 'n' -> {
                    System.out.println("Thank you!!!");
                    System.exit(0);
                }
                default -> {
                    System.out.println("Invalid input");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void main(String[] args) {
        new MyJdbcRowSetEmployee().viewAllEmployeeByCachedRowSet();
    }
}
