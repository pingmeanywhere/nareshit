package com.myjdbc;

import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.JdbcRowSet;
import javax.sql.rowset.RowSetFactory;
import javax.sql.rowset.RowSetProvider;
import java.sql.SQLException;
import java.util.Scanner;

public class MyRowSetIntroduction {

    static String url = "jdbc:oracle:thin:@localhost:1521:FREE";
    static String user = "aquib";
    static String password = "aquib123";
    Scanner sc = new Scanner(System.in);

    public void method1() {
        try {

            RowSetFactory rsf = RowSetProvider.newFactory();
            JdbcRowSet jrs = rsf.createJdbcRowSet();

            jrs.setUrl(url);
            jrs.setUsername(user);
            jrs.setPassword(password);


            jrs.setCommand("SELECT * FROM EMPLOYEE");

            jrs.execute();

            jrs.afterLast();

            while (jrs.previous()) {
                System.out.println(jrs.getString("efname") + " : " + jrs.getDouble("esal"));
            }

            System.out.println("FIRST ROW");
            jrs.absolute(1);
            System.out.println(jrs.getString("efname") + " : " + jrs.getDouble("esal"));

            System.out.println("RELATIVE ROW");
            jrs.relative(3);
            System.out.println(jrs.getString("efname") + " : " + jrs.getDouble("esal"));

            jrs.setCommand("SELECT * FROM EMPLOYEE ORDER BY ESAL DESC");
            jrs.execute();

            System.out.println("ORDER BY SALARY");
            while (jrs.next()) {
                System.out.println(jrs.getString("efname") + " : " + jrs.getDouble("esal"));
            }


        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void method2() {

        System.out.println("Implementing cached row set");
        try {

            System.out.println("Enter employee id : ");
            String id = sc.nextLine().strip();
            System.out.println("Enter new salary : ");
            double salary = Double.parseDouble(sc.nextLine().strip());

            RowSetFactory rsf = RowSetProvider.newFactory();

            CachedRowSet crs = rsf.createCachedRowSet();

            crs.setUrl(url);
            crs.setUsername(user);
            crs.setPassword(password);

            crs.setCommand("SELECT * FROM EMPLOYEE");
            crs.execute();

            int count = 0;
            while (crs.next()) {
                if (count > 0) {
                    count++;
                }
                String currentId = crs.getString("eid");
                if (currentId.equals(id)) {
                    count++;
                    crs.updateDouble("esal", salary);
                    crs.updateRow();
                    try {
                        crs.acceptChanges();
                    } catch (SQLException e) {
                        System.out.println(e.getMessage());
                    }
                }
            }

            if (count > 0) {
                System.out.println("Updated succesfuully");
            } else {
                System.out.println("Failed to update");
            }


            System.out.println("do you want to see the updated result y/n");
            char choice = sc.next().charAt(0);
            switch (choice) {
                case 'y' -> {
                    System.out.println("COUNT : " + count);
                    crs.relative(-count);

                    System.out.println(crs.getString("eid") + " : " + crs.getDouble("esal"));
                }
                case 'n' -> {
                    System.out.println("Thank you!!!");
                    System.exit(0);
                }
                default -> {
                    System.out.println("Invalid input");
                }
            }

            System.out.println(crs.getString("efname") + " : " + crs.getDouble("esal"));


        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void main(String[] args) {
        MyRowSetIntroduction mrsi = new MyRowSetIntroduction();

        mrsi.method2();
    }
}
