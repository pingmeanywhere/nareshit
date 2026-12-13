package com.myjdbc.tasks.easyTask;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class FoodTask {

    Scanner sc = new Scanner(System.in);


    void insertFoodItem(String name, double price, Connection con) {

        try {

            PreparedStatement ps = con.prepareStatement("INSERT INTO food VALUES(?, ?, ?)");
            int foodId = (int) (Math.random() * 1000);

            ps.setInt(1, foodId);
            ps.setString(2, name);
            ps.setDouble(3, price);

            int rowCount = ps.executeUpdate();

            if (rowCount == 1) {
                System.out.println("Food inserted successfully");
            } else {
                System.out.println("Failed to insert food item");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    void displayAllFoodItems(Connection con) {
        try {

            PreparedStatement ps = con.prepareStatement("SELECT * FROM food");

            ResultSet rs = ps.executeQuery();

            boolean flag = false;
            while (rs.next()) {
                flag = true;
                System.out.println(rs.getInt(1)
                        + " " + rs.getString(2)
                        + " " + rs.getDouble(3));
            }

            if (!flag) {
                System.out.println("No food items available");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void insertFoodOrder(int foodId, int quantity, double totalPrice, Connection con) {
        try {

            PreparedStatement ps = con.prepareStatement("INSERT INTO FOODORDERS VALUES(?, ?, ?, ?)");
            int orderId = (int) (Math.random() * 1000);

            ps.setInt(1, orderId);
            ps.setInt(2, foodId);
            ps.setInt(3, quantity);
            ps.setDouble(4, totalPrice);

            int rowCount = ps.executeUpdate();

            if (rowCount == 1) {
                System.out.println("Order inserted in the food order");
            } else {
                System.out.println("Failed to insert order");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    void displayFoodPriceAndTotal(int foodId, int quantity, Connection con) {
        try {

            PreparedStatement ps = con.prepareStatement("SELECT * FROM food WHERE id = ?");

            ps.setInt(1, foodId);

            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                System.out.println("Food item not found with id " + foodId);
            }

            double price = rs.getDouble(3);

            double totalPrice = (price * quantity);

            System.out.println("Food Name : " + rs.getString(2));
            System.out.println("Food Price : " + rs.getString(3));
            System.out.println("Total Price " + totalPrice);

            System.out.println("ENter 1 for insert order or any other for exit");
            int choice = Integer.parseInt(sc.nextLine());
            if (choice == 1) {
                insertFoodOrder(foodId, quantity, totalPrice, con);
            }


        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void viewAllOrders(Connection con) {
        try {

            PreparedStatement ps = con.prepareStatement("SELECT * FROM foodorders");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(rs.getInt(1)
                        + " " + rs.getInt(2)
                        + " " + rs.getInt(3)
                        + " " + rs.getDouble(4));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void processFoodItems() {
        try {
            Connection con = DbConnection.getCon();

            System.out.println("Welcome to Food Manager tell me \nare you admin : y/n");
            char ch = sc.nextLine().charAt(0);

            boolean isAdmin = false;

            if (ch == 'y') {
                isAdmin = true;
            }

            while (true) {
                System.out.println("Enter what you want : 1) display," +
                        "2) dispaly and calculte and buy, 3) view all orders,4) exit, "
                        + (isAdmin ? " 5) Insert food" : ""));

                int choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1 -> {
                        System.out.println("Diplaying all food items");
                        displayAllFoodItems(con);
                    }
                    case 2 -> {
                        System.out.println("Enter food id and quantity");

                        displayFoodPriceAndTotal(Integer.parseInt(sc.nextLine()), Integer.parseInt(sc.nextLine()), con);
                    }

                    case 3 -> {
                        System.out.println("View all orders");
                        viewAllOrders(con);
                    }

                    case 4 -> {
                        System.out.println("Thank YOu");
                        System.exit(0);
                    }
                    case 5 -> {
                        if (!isAdmin) {
                            System.out.println("Unauthorized");
                            System.exit(0);
                        }
                        System.out.println("Enter name and price of the food");
                        insertFoodItem(sc.nextLine(), Double.parseDouble(sc.nextLine()), con);
                    }
                }
            }


        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void main(String[] args) {
        FoodTask foodTask = new FoodTask();

        foodTask.processFoodItems();
    }
}
