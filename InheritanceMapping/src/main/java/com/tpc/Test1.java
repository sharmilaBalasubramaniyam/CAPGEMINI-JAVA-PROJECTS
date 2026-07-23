package com.tpc;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.mapped.HBUtil;

public class Test1 {

    public static void main(String[] args) {

        Vehicle v= new Car("BMW", 4500000, 5);
        Vehicle v1= new Bike("Yamaha", 150000, 45);

        Session session = HBUtil.getSessionFactory().openSession();
        Transaction transaction = session.beginTransaction();

        session.persist(v);
        session.persist(v1);

        transaction.commit();
        session.close();

        System.out.println("Data Inserted Successfully...");
    }
}