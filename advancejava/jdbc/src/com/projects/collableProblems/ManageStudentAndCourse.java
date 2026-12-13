package com.projects.collableProblems;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;

public class ManageStudentAndCourse {


    /*
        CREATE TABLE stdata (id NUMBER(3) PRIMARY KEY, name VARCHAR2(20), email VARCHAR2(20));
        CREATE TABLE stcourse (id NUMBER(3), sid NUMBER(3), name VARCHAR2(20), fee NUMBER(6,2),
         FOREIGN KEY (sid) REFERENCES stdata(id));


        CREATE OR REPLACE PROCEDURE registerStudent(sid NUMBER, sname VARCHAR2, semail VARCHAR2, cid NUMBER,
        cname VARCHAR2, fee NUMBER) IS
        BEGIN
            INSERT INTO stdata VALUES(sid, sname, semail);
            INSERT INTO stcourse VALUES (cid, sid, cname, fee);
        END;
        /
     */

    static String driver = "oracle.jdbc.OracleDriver";
    static String url = "jdbc:oracle:thin:@localhost:1521:FREE";
    static String user = "aquib";
    static String password = "aquib123";

    Scanner sc = new Scanner(System.in);

    void insertStudentData() {
        try {

            Class.forName("oracle.jdbc.OracleDriver");

            Connection con = DriverManager.getConnection(url, user, password);

            CallableStatement cs = con.prepareCall("{call registerStudent(?,?,?,?,?,?)}");

            System.out.println("Enter student Id : ");
            int sid = Integer.parseInt(sc.nextLine());

            System.out.println("Enter student Name : ");
            String sname = sc.nextLine();

            System.out.println("Enter student  Email : ");
            String semail = sc.nextLine();

            System.out.println("Enter Course Id : ");
            int cid = Integer.parseInt(sc.nextLine());

            System.out.println("Enter Course Name : ");
            String cname = sc.nextLine();

            System.out.println("Enter Course  Fee ");
            double cfee = Double.parseDouble(sc.nextLine());


            cs.setInt(1, sid);
            cs.setString(2, sname);
            cs.setString(3, semail);
            cs.setInt(4, cid);
            cs.setString(5, cname);
            cs.setDouble(6, cfee);

            boolean isStudnetInserted = cs.execute();

            if (!isStudnetInserted) {
                System.out.println("DATA INSERTED INTO THE TABLE");
            } else {
                System.out.println("FAILED TO INSERT DATA");
            }


        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    static void main(String[] args) {
        new ManageStudentAndCourse().insertStudentData();
    }
}
