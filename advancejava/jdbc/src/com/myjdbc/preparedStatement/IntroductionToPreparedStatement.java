package com.myjdbc.preparedStatement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class IntroductionToPreparedStatement {

    Scanner sc = new Scanner(System.in);

    void addBookIntoTheLibrary() {
        try {

            Connection con = DBConnection.getCon();
            PreparedStatement ps = con.prepareStatement("INSERT INTO LIBRARY VALUES (?, ?, ?, ?, ?)");

            System.out.println("Adding the book into the library");

            System.out.println("Enter book id : ");
            String bookId = sc.nextLine();

            System.out.println("Enter book name : ");
            String bookName = sc.nextLine();

            System.out.println("Enter book author name : ");
            String author = sc.nextLine();

            System.out.println("Enter book genera (HORROR, CRIME) : ");
            String genere = sc.nextLine();

            System.out.println("Enter book price : ");
            int price = Integer.parseInt(sc.nextLine());


            // SET ALL VALUES AT THE INDEX
            ps.setString(1, bookId);
            ps.setString(2, bookName);
            ps.setString(3, author);
            ps.setString(4, genere);
            ps.setInt(5, price);

            int rowCount = ps.executeUpdate();

            if (rowCount == 1) {
                System.out.println("Book added in the library");
            } else {
                System.out.println("Failed to add the book into the library");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void getBookFromTheLibrarayById() {
        try {
            Connection con = DBConnection.getCon();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM LIBRARY WHERE bookid = ?");

            System.out.println("Enter book id to search : ");
            String bookId = sc.nextLine().strip();

            ps.setString(1, bookId);

            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                System.out.println("BOOK NOT FOUND with id : " + bookId);
            } else {
                printBook(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void updateBookCostByID() {
        try {
            Connection con = DBConnection.getCon();
            PreparedStatement ps = con.prepareStatement("UPDATE LIBRARY SET bookcost = ? WHERE bookid = ?");

            System.out.println("Enter book id to search : ");
            String bookId = sc.nextLine().strip();
            System.out.println("Enter new book price");
            double price = Double.parseDouble(sc.nextLine().strip());

            ps.setDouble(1, price);
            ps.setString(2, bookId);

            int rowCount = ps.executeUpdate();

            if (rowCount == 1) {
                System.out.println("Book updated successfully");
            } else {
                System.out.println("BOOK NOT FOUND with id : " + bookId);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void printBook(ResultSet rs) throws SQLException {
        System.out.println(rs.getString("bookid")
                + "     " + rs.getString("bookname")
                + "     " + rs.getString("author")
                + "     " + rs.getString("genere")
                + "     " + rs.getString("bookcost")
        );

    }

    static void main(String[] args) {
        IntroductionToPreparedStatement itps = new IntroductionToPreparedStatement();
//        itps.addBookIntoTheLibrary();
//        itps.getBookFromTheLibrarayById();
        itps.updateBookCostByID();
    }
}
