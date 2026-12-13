package com.projects.oderPlacementSystem;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Savepoint;
import java.util.Scanner;

public class OrderPlacementSystem {

    Scanner sc = new Scanner(System.in);

    String checkProductQuery = "SELECT * FROM PRODUCT WHERE id = ?";
    String createOrderQuery = "INSERT INTO ORDERS VALUES(?, ?, ?, ?, ?)";
    String createPaymentQuery = "INSERT INTO PAYMENT VALUES(?, ?, ?, ?)";
    String updateProductQuantity = "UPDATE PRODUCT SET quantity = quantity - ? WHERE id = ?";


    void placeOrder() {

        System.out.println("Placing An Order");
        try {

            Connection con = DBConnection.getCon();

            System.out.println("AutoCommit is : " + con.getAutoCommit());
            con.setAutoCommit(false);
            System.out.println("AutoCommit is : " + con.getAutoCommit());

            PreparedStatement getProduct = con.prepareStatement(checkProductQuery);

            System.out.println("Enter details mentioned here");
            System.out.println("Enter customer name : ");
            String customerName = sc.nextLine();

            System.out.println("Enter product id you want to purchase");
            int prodId = Integer.parseInt(sc.nextLine().strip());

            getProduct.setInt(1, prodId);
            ResultSet rs = getProduct.executeQuery();

            if (!rs.next()) {
                throw new RuntimeException("Product not found with id : " + prodId);
            }

            System.out.println("Enter the quantity to purchase ");
            int quantity = Integer.parseInt(sc.nextLine().strip());

            int prodStock = rs.getInt("quantity");

            if (prodStock < quantity) {
                throw new RuntimeException("Stock not available");
            }

            // Updating the stock after purchase
            PreparedStatement updateProductStock = con.prepareStatement(updateProductQuantity);
            updateProductStock.setInt(1, quantity);
            updateProductStock.setInt(2, prodId);

            int updateStockRowCount = updateProductStock.executeUpdate();

            if (updateStockRowCount != 1) {
                throw new RuntimeException("Failed to update the stock of the product");
            }

            // Everything looks then we can create a save point here
            Savepoint sp = con.setSavepoint();


            System.out.println("Inserting the data in the order table");

            double totalAmount = quantity * rs.getDouble("price");
            PreparedStatement insertOrder = con.prepareStatement(createOrderQuery);

            int orderId = (int) (Math.random() * 1000);
            insertOrder.setInt(1, orderId);
            insertOrder.setString(2, customerName);
            insertOrder.setInt(3, prodId);
            insertOrder.setInt(4, quantity);
            insertOrder.setDouble(5, totalAmount);

            int orderRowCount = insertOrder.executeUpdate();

            if (orderRowCount != 1) {
                throw new RuntimeException("Failed to create order!!!");
            }

            System.out.println("Order created successfully");

            PreparedStatement insertPayment = con.prepareStatement(createPaymentQuery);

            System.out.println("Insert the payment details");
            int paymentId = (int) (Math.random() * 1000);

            insertPayment.setInt(1, paymentId);
            insertPayment.setInt(2, orderId);
            insertPayment.setDouble(3, totalAmount);
            insertPayment.setString(4, "SUCCESS");

            int paymentRowCount = insertPayment.executeUpdate();

            if (paymentRowCount != 1) {
                System.out.println("Failed to process the payment!!!");
                con.rollback(sp);
            }


            System.out.println("Product purchased successfully");
            con.commit();


        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void main(String[] args) {
        OrderPlacementSystem ops = new OrderPlacementSystem();
        ops.placeOrder();
    }
}
