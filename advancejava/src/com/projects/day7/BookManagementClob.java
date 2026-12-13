package com.projects.day7;

import java.io.*;
import java.sql.Clob;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class BookManagementClob {

    void insertBook() {

        System.out.println("Inserting book details");

        String bookInsertQuery = "INSERT INTO clobbook VALUES(?, ?, ?, ?)";
        try {

            Connection con = DbConnection.getCon();

            PreparedStatement insertPs = con.prepareStatement(bookInsertQuery);

            File file = new File("D:\\streams\\books\\desc.txt");

            System.out.println(file.isFile());

            BufferedReader br = new BufferedReader(new FileReader("D:\\streams\\images\\books\\desc.txt"));

            insertPs.setInt(1, 101);
            insertPs.setString(2, "The Book Which Lost");
            insertPs.setString(3, "Aquib");
            insertPs.setClob(4, br);


            int rowCountBookInsert = insertPs.executeUpdate();

            if (rowCountBookInsert == 0) {
                throw new RuntimeException("Book not inserted successfully");
            } else {
                System.out.println("Book Inserted successfully");
            }

            br.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void retrieveBook() {

        System.out.println("Retrieving book details");

        String bookRetrieveQuery = "SELECT * FROM clobbook WHERE id = ?";
        try {

            Connection con = DbConnection.getCon();

            PreparedStatement retrievePs = con.prepareStatement(bookRetrieveQuery);

            retrievePs.setInt(1, 101);

            ResultSet rs = retrievePs.executeQuery();

            if(!rs.next()) {
                throw new RuntimeException("Book Not found in table");
            }

            BufferedWriter bw = new BufferedWriter(new FileWriter("D:\\streams\\images\\books\\data.txt"));
            bw.write("ID : " + rs.getString(1));
            bw.newLine();

            bw.write("Book Name : " + rs.getString(2));
            bw.newLine();

            bw.write("Author : " + rs.getString(3));
            bw.newLine();

            bw.write("Description : ");


            Clob clob = rs.getClob(4);

            Reader reader = clob.getCharacterStream();
            BufferedReader br = new BufferedReader(reader);

            String line;
            while ((line = br.readLine()) != null) {
                bw.write(line);
            }


            br.close();
            bw.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void main(String[] args) {
        BookManagementClob bmc = new BookManagementClob();
        bmc.retrieveBook();
    }
}
