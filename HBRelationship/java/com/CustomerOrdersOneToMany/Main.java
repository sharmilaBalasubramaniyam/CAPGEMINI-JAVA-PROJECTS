package com.CustomerOrdersOneToMany;

public class Main {

    public static void main(String[] args) {

        CustomerDAO dao = new CustomerDAO();

        // Save Customer with 4 Orders
        dao.save();

        // Retrieve Customer and Orders
        // dao.retrieve();

        // Update Order Amount
        // dao.updateOrderAmount();

        // Delete Order
        // dao.deleteOrder();

    }
}