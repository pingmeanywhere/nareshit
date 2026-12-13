package com.myjdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class PreparedStatementAssignment {

    static String driver = "oracle.jdbc.OracleDriver";
    static String url = "jdbc:oracle:thin:@localhost:1521:FREE";
    static String user = "aquib";
    static String password = "aquib123";

    Scanner sc = new Scanner(System.in);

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

    public void addBook(String bookId, String bookName, String author, String genere, int price,
                        PreparedStatement addBook) {

        try {
            addBook.setString(1, bookId);
            addBook.setString(2, bookName);
            addBook.setString(3, author);
            addBook.setString(4, genere);
            addBook.setInt(5, price);

            int rowCount = addBook.executeUpdate();

            if (rowCount == 1) {
                System.out.println("Book Added in the libaray with id : " + bookId);
            } else {
                System.out.println("Failed to add the book");
            }
        } catch (Exception e) {
            // TODO: handle exception
        }
    }

    public void retriveBook(String bookId, PreparedStatement reteriveBook) {
        try {

            reteriveBook.setString(1, bookId);

            ResultSet rs = reteriveBook.executeQuery();

            if (rs.next()) {

                System.out.println("ID : " + rs.getString(1) + "\nName : " + rs.getString(2) + "\nAuthor : "
                        + rs.getString(3) + "\nGenere : " + rs.getString(3) + "\nPrice : " + rs.getString(5));

            } else {
                System.out.println("Book not found with id : " + bookId);
            }

        } catch (Exception e) {
            // TODO: handle exception
        }
    }

    public void retrieveAllBooks(PreparedStatement reteriveAllBooks) {
        try {
            ResultSet rs = reteriveAllBooks.executeQuery();

            if (!rs.next()) {
                System.out.println("No rows returned");
                return;
            }

            while (rs.next()) {
                System.out.println("ID : " + rs.getString(1) + "\nName : " + rs.getString(2) + "\nAuthor : "
                        + rs.getString(3) + "\nGenere : " + rs.getString(3) + "\nPrice : " + rs.getString(5));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteBook(String bookId, PreparedStatement deleteBook) {
        try {

            deleteBook.setString(1, bookId);

            int rowCount = deleteBook.executeUpdate();

            if (rowCount == 1) {
                System.out.println("Book deleted successfull : id : " + bookId);
            } else {
                System.out.println("Book not found to delete");
            }

        } catch (Exception e) {
            // TODO: handle exception
        }
    }

    public void libraryManager() {

        try {

            Connection con = getCon();

            while (true) {
                System.out.println(
                        "\n\n1) Add book, 2) retrive book , 3) view all books, " + "\n4) delete book, 5) exit");

                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1 -> {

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

                        PreparedStatement addBook = con.prepareStatement("INSERT INTO LIBRARY VALUES(?, ?, ?, ?, ?)");
                        addBook(bookId, bookName, author, genere, price, addBook);

                    }
                    case 2 -> {
                        System.out.println("Retrieving the book from the library");
                        System.out.println("enter the book id");
                        String bookId = sc.nextLine();

                        PreparedStatement reteriveBook = con.prepareStatement("SELECT * FROM LIBRARY WHERE bookId = ?");
                        retriveBook(bookId, reteriveBook);

                    }
                    case 3 -> {
                        System.out.println("Showing all the books from library : ");

                        PreparedStatement reteriveAllBooks = con.prepareStatement("SELECT * FROM LIBRARY");
                        retrieveAllBooks(reteriveAllBooks);
                    }
                    case 4 -> {
                        System.out.println("Deleting the book from the library");
                        System.out.println("enter the book id");
                        String bookId = sc.nextLine();

                        PreparedStatement deleteBook = con.prepareStatement("DELETE FROM LIBRARY WHERE bookId = ?");
                        deleteBook(bookId, deleteBook);

                    }
                    case 5 -> {
                        System.out.println("Thank you!!!");
                        System.exit(0);
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void main(String[] args) {

        PreparedStatementAssignment psa = new PreparedStatementAssignment();
        psa.libraryManager();

    }
}
