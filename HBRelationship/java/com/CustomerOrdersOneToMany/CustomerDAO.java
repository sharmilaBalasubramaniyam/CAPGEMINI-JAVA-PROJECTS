package com.CustomerOrdersOneToMany;

import java.util.Date;

import org.hibernate.Session;

public class CustomerDAO {

    // 1. Save One Customer with 4 Orders
    public void save() {

        Session ses = HBUtil.getSesFac().openSession();
        ses.beginTransaction();

        Customer customer = new Customer("Sharmila", "9876543210");

        Order o1 = new Order(new Date(), 50000);
        Order o2 = new Order(new Date(), 1500);
        Order o3 = new Order(new Date(), 800);
        Order o4 = new Order(new Date(), 1200);

        customer.addOrder(o1);
        customer.addOrder(o2);
        customer.addOrder(o3);
        customer.addOrder(o4);

        ses.persist(customer);

        ses.getTransaction().commit();
        ses.close();

        System.out.println("Customer and Orders Saved Successfully.");
    }

    // 2. Retrieve Customer with Orders
    public void retrieve() {

        Session ses = HBUtil.getSesFac().openSession();
        ses.beginTransaction();

        Customer customer = ses.get(Customer.class, 1);

        if (customer != null) {

            System.out.println("Customer ID : " + customer.getCustId());
            System.out.println("Customer Name : " + customer.getCustName());
            System.out.println("Mobile : " + customer.getMobile());

            System.out.println("\nOrders");

            for (Order o : customer.getOrders()) {

                System.out.println("Order ID : " + o.getOrdId());
                System.out.println("Order Date : " + o.getOrdDate());
                System.out.println("Amount : " + o.getTotalAmount());
                System.out.println("---------------------------");
            }

        } else {

            System.out.println("Customer Not Found.");

        }

        ses.getTransaction().commit();
        ses.close();

    }

    // 3. Update One Order Amount
    public void updateOrderAmount() {

        Session ses = HBUtil.getSesFac().openSession();
        ses.beginTransaction();

        Order order = ses.get(Order.class, 2);

        if (order != null) {

            order.setTotalAmount(25000);

            System.out.println("Order Amount Updated Successfully.");

        } else {

            System.out.println("Order Not Found.");

        }

        ses.getTransaction().commit();
        ses.close();

    }

    // 4. Delete One Order
    public void deleteOrder() {

        Session ses = HBUtil.getSesFac().openSession();
        ses.beginTransaction();

        Order order = ses.get(Order.class, 2);

        if (order != null) {

            ses.remove(order);

            System.out.println("Order Deleted Successfully.");

        } else {

            System.out.println("Order Not Found.");

        }

        ses.getTransaction().commit();
        ses.close();

    }

}