package com.myjdbc.blobClob;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.Reader;
import java.sql.*;

public class IntroductionToClob {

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

        String insertFileQuery = "INSERT INTO mydata2 VALUES(?, ?)";
        try {

            Connection con = getCon();

            PreparedStatement insertFilePs = con.prepareStatement(insertFileQuery);

            FileReader fr = new FileReader("D:\\streams\\images\\file1.txt");
            insertFilePs.setString(1, "101");
            insertFilePs.setClob(2, fr);

            int rowCountInsertFile = insertFilePs.executeUpdate();

            if (rowCountInsertFile == 0) {
                throw new RuntimeException("Failed to insert file");
            } else {
                System.out.println("File Inserted successfully");
            }


        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    void method2() {

        String retrieveFileQuery = "SELECT file_data FROM mydata2 WHERE id = ?";
        try {

            Connection con = getCon();

            PreparedStatement retrieveFilePs = con.prepareStatement(retrieveFileQuery);
            retrieveFilePs.setString(1, "101");

            ResultSet rs = retrieveFilePs.executeQuery();

            if (rs.next()) {

                Clob clob = rs.getClob(1);

                Reader data = clob.getCharacterStream();

                BufferedReader br = new BufferedReader(data);
                FileWriter fw = new FileWriter("D:\\streams\\images\\file_rtr.txt", true);

                String line;
                while ((line = br.readLine()) != null) {
                    fw.write(line);
                }

                br.close();
                fw.close();

                System.out.println("File data retrieved");

            } else {
                throw new RuntimeException("Failed to read the file");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    static void main(String[] args) {
        IntroductionToClob itc = new IntroductionToClob();
        itc.method2();
    }
}
