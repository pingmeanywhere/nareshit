package com.myjdbc.transactions;

import java.sql.*;
import java.util.Scanner;

public class HomeAssignmentTransaction {

    static String driver = "oracle.jdbc.OracleDriver";
    static String url = "jdbc:oracle:thin:@localhost:1521:FREE";
    static String user = "aquib";
    static String password = "aquib123";

    static Scanner sc = new Scanner(System.in);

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


    void bookTicket(String movieId, String customerId, int seatNumber) {

        String getMovieQuery = "SELECT * FROM MOVIESEATS WHERE MOVIEID = ?";
        String lockTicketQuery = "UPDATE MOVIESEATS SET AVAILABLESEATS  = AVAILABLESEATS  - 1 WHERE MOVIEID = ? AND AVAILABLESEATS  > 0";
        String insertBookingQuery = "INSERT INTO MOVIEBOOKINGS VALUES(?, ?, ?, ?, ?)";
        String getPaymentQuery = "SELECT * FROM MOVIEPAYMENT WHERE CUSTOMERID = ?";
        String confirmMovieTicketQuery = "UPDATE MOVIEBOOKINGS SET status='CONFIRMED' WHERE bookingid=?";

        try {

            System.out.println("Checking seats availability");
            checkAvailability(movieId);

            Connection con = getCon();

            con.setAutoCommit(false);

            if (con.getAutoCommit()) {
                throw new RuntimeException("Autocommit is still true after making it false");
            }

            PreparedStatement getMoviePs = con.prepareStatement(getMovieQuery);
            getMoviePs.setString(1, movieId);
            ResultSet rs = getMoviePs.executeQuery();

            if (!rs.next()) {
                throw new RuntimeException("Movie Not Found");
            }

            PreparedStatement bookTicketPs = con.prepareStatement(lockTicketQuery);
            bookTicketPs.setString(1, movieId);

            int bookingCount = bookTicketPs.executeUpdate();

            if (bookingCount != 1) {
                throw new RuntimeException("Seats Not Available");
            }

            /*
             INSERTING THE MOVIE BOOKING IN THE TABLE
            */
            PreparedStatement insertBooking = con.prepareStatement(insertBookingQuery);

            String bookingId = "B" + (int) (Math.random() * 1000);

            insertBooking.setString(1, bookingId);
            insertBooking.setString(2, movieId);
            insertBooking.setString(3, customerId);
            insertBooking.setInt(4, seatNumber);
            insertBooking.setString(5, "Pending Payment");

            int movieInsertRowCount = insertBooking.executeUpdate();

            if (movieInsertRowCount != 1) {
                throw new RuntimeException("Movie Not Inserted In the Bookings");
            }

            System.out.println("Seat Locked For Movie : " + movieId);
            Savepoint sp = con.setSavepoint();


            PreparedStatement getPaymentPs = con.prepareStatement(getPaymentQuery);
            getPaymentPs.setString(1, customerId);

            ResultSet paymentrs = getPaymentPs.executeQuery();

            if (!paymentrs.next()) {
                throw new RuntimeException("Payment not found for customer id : " + customerId);
            }

            String paymentStatus = paymentrs.getString("paymentstatus");
            if (!paymentStatus.equalsIgnoreCase("SUCCESS")) {
                System.out.println("Payment failed for customer: " + customerId);
                con.rollback(sp);
            } else {

                PreparedStatement confirmTicketPs = con.prepareStatement(confirmMovieTicketQuery);
                confirmTicketPs.setString(1, bookingId);

                int confirmTicketRowCount = confirmTicketPs.executeUpdate();
                if (confirmTicketRowCount != 1) {
                    throw new RuntimeException("Critical Error Occurred");
                }

                con.commit();
                System.out.println("Ticket Booked Successfully");

                System.out.println("Movie Tikcet Availability after booking");
                checkAvailability(movieId);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void checkAvailability(String movieId) {
        String checkAvailableSeats = "SELECT * FROM movieseats WHERE movieid = ?";
        try {

            Connection con = getCon();
            PreparedStatement ps = con.prepareStatement(checkAvailableSeats);
            ps.setString(1, movieId);

            ResultSet rs = ps.executeQuery();
            if (!rs.next()) {
                throw new RuntimeException("Movie Not Found In The Theater");
            }

            System.out.println("MOVIE DETAILS");

            System.out.println(rs.getString("movieId")
                    + " " + rs.getString("movieName")
                    + " " + rs.getInt("availableSeats")
                    + " " + rs.getInt("totalSeats")
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void cancelTicket(String bookingId, String customerId) {

        String getTicketBookingQuery = "SELECT * FROM MOVIEBOOKINGS WHERE BOOKINGID = ? AND CUSTOMERID = ?";
        String deleteBookingQuery = "DELETE FROM MOVIEBOOKINGS WHERE BOOKINGID = ? AND CUSTOMERID = ?";

        String updateBookingStatus = "UPDATE MOVIEBOOKINGS SET STATUS = 'Cancelled' WHERE BOOKINGID = ? AND CUSTOMERID = ?";
        String increaseAvailableSeats = "UPDATE MOVIESEATS SET AVAILABLESEATS = AVAILABLESEATS  + 1 WHERE MOVIEID = ?";
        try {

            Connection con = getCon();
            con.setAutoCommit(false);


            PreparedStatement ps = con.prepareStatement(getTicketBookingQuery);
            ps.setString(1, bookingId);
            ps.setString(2, customerId);

            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                throw new RuntimeException("Booking Not Found With the given details");
            }

            String bookingStatus = rs.getString("status");
            String movieId = rs.getString("movieid");

            if (!bookingStatus.equalsIgnoreCase("CONFIRMED")) {
                PreparedStatement deleteRecord = con.prepareStatement(deleteBookingQuery);

                deleteRecord.setString(1, bookingId);
                deleteRecord.setString(2, customerId);
                int deleteBookingCount = deleteRecord.executeUpdate();

                if (deleteBookingCount != 1) {
                    throw new RuntimeException("Something went wrong while deleting the ticket");
                }

                System.out.println("Ticket Cancelled Successfully: It was not confirmed though");
                con.commit();
                return;
            }

            PreparedStatement updateToCancelled = con.prepareStatement(updateBookingStatus);
            updateToCancelled.setString(1, bookingId);
            updateToCancelled.setString(2, customerId);

            int cancelledRowCount = updateToCancelled.executeUpdate();

            if (cancelledRowCount != 1) {
                throw new RuntimeException("Failed to cancel the booking. Internal server error");
            }

            PreparedStatement increaseCount = con.prepareStatement(increaseAvailableSeats);
            increaseCount.setString(1, movieId);
            int seatIncreaseCount = increaseCount.executeUpdate();

            if (seatIncreaseCount != 1) {
                throw new RuntimeException("Critical Error Occured");
            }

            con.commit();

            System.out.println("Ticket Booking Cancelled Successfully");


        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    static void main(String[] args) {
        HomeAssignmentTransaction hat = new HomeAssignmentTransaction();

        System.out.println("Enter you choice 1) Check Tickets, 2) Book Ticket, 3) Cancel Ticket");
        int choice = Integer.parseInt(sc.nextLine());

        switch (choice) {
            case 1 -> {
                System.out.println("Enter Movie Id to check availability");
                hat.checkAvailability(sc.nextLine());
            }
            case 2 -> {
                System.out.println("Enter Movie ID, Customer Id and Seat Number in same order");
                hat.bookTicket(sc.nextLine(), sc.nextLine(), Integer.parseInt(sc.nextLine()));
            }
            case 3 -> {
                System.out.println("Enter Booking ID, Customer Id in same order");
                hat.cancelTicket(sc.nextLine(), sc.nextLine());
            }
            default -> System.out.println("Invalid Choice");
        }

    }
}
