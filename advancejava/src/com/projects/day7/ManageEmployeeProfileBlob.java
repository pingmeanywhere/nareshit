package com.projects.day7;

import java.io.*;
import java.sql.Blob;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ManageEmployeeProfileBlob {

    void insertEmployeeDetails() {

        System.out.println("Inserting employee details");

        String insertEmployeeQuery = "INSERT INTO blobemp VALUES(?, ?, ?)";
        try {
            Connection con = DbConnection.getCon();

            PreparedStatement insertPs = con.prepareStatement(insertEmployeeQuery);

            FileInputStream fis = new FileInputStream("D:\\streams\\images\\subh.jpg");

            insertPs.setString(1, "101");
            insertPs.setString(2, "Shubh");
            insertPs.setBlob(3, fis, fis.available());

            int rowCountInsert = insertPs.executeUpdate();

            if (rowCountInsert == 0) {
                throw new RuntimeException("Failed to insert employee details");
            } else {
                System.out.println("Employee details inserted in the database");
            }

            fis.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    void retrieveEmployeeDetails() {
        System.out.println("Retrieving the employee information");

        String retrieveEmployeeQuery = "SELECT * FROM blobemp WHERE id = ?";
        try {

            Connection con = DbConnection.getCon();

            PreparedStatement retrievePs = con.prepareStatement(retrieveEmployeeQuery);
            retrievePs.setString(1, "101");

            ResultSet rs = retrievePs.executeQuery();

            File file = new File("D:\\streams\\images\\shubh");
            file.mkdir();

            FileOutputStream fos = new FileOutputStream("D:\\streams\\images\\shubh\\again_subh.jpg");

            BufferedWriter bw = new BufferedWriter(new FileWriter("D:\\streams\\images\\shubh\\details.txt"));

            if (rs.next()) {
                Blob blob = rs.getBlob(3);
                byte[] bytes = blob.getBytes(1, (int) blob.length());
                fos.write(bytes);
                bw.write(rs.getString(1));
                bw.newLine();
                bw.write(rs.getString(2));
            } else {
                throw new RuntimeException("Employee not found");
            }

            fos.close();
            bw.close();


        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void main(String[] args) {
        ManageEmployeeProfileBlob mepb = new ManageEmployeeProfileBlob();
        mepb.retrieveEmployeeDetails();
    }
}
