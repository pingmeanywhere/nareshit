package com.myjdbc.blobClob;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.sql.*;

public class IntroductionToBlob {


    static String driver = "oracle.jdbc.OracleDriver";
    static String url = "jdbc:oracle:thin:@localhost:1521:FREE";
    static String user = "aquib";
    static String password = "aquib123";


    Connection getCon() {
        Connection con = null;
        try {
            Class.forName(driver);
            con = DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }


    void method1() {
        String insertImageQuery = "INSERT INTO mydata VALUES(?, ?)";

        try {

            Connection con = getCon();

            PreparedStatement insertPs = con.prepareStatement(insertImageQuery);

            FileInputStream fis = new FileInputStream("D:\\streams\\images\\ppt_background.png");

            insertPs.setString(1, "101");
            insertPs.setBlob(2, fis, fis.available());

            int rowCountInsertImage = insertPs.executeUpdate();

            if (rowCountInsertImage == 0) {
                throw new RuntimeException("Failed to insert image");
            } else {
                System.out.println("Image inserted successfully");
            }

            fis.close();


        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void method2() {

        String retrieveImageQuery = "SELECT pic_data FROM mydata WHERE id = ?";
        try {

            Connection con = getCon();

            System.out.println("Now retrieving the data : ");

            PreparedStatement retrievePs = con.prepareStatement(retrieveImageQuery);
            retrievePs.setString(1, "101");

            ResultSet rs = retrievePs.executeQuery();

            FileOutputStream fos = new FileOutputStream("D:\\streams\\images\\ppt_background_rtr.png");

            if (rs.next()) {

                Blob blob = rs.getBlob(1);

                byte[] bytes = blob.getBytes(1, (int) blob.length());
                fos.write(bytes);

                System.out.println("Image retrieved successfully");

            } else {
                System.out.println("Failed to retrieve the image");
            }

            fos.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


//    D:\streams\images\ppt_background.png

    static void main(String[] args) {
        IntroductionToBlob itb = new IntroductionToBlob();

        itb.method2();

    }
}
