package com.mappedsuperclass;



import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.util.HibernateUtil;

public class ProductDAO {

    public void addElectronics(Electronics e) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.persist(e);

        tx.commit();
        session.close();

        System.out.println("Electronics Added Successfully.");
    }

    public void addClothing(Clothing c) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.persist(c);

        tx.commit();
        session.close();

        System.out.println("Clothing Added Successfully.");
    }

    public void addFurniture(Furniture f) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.persist(f);

        tx.commit();
        session.close();

        System.out.println("Furniture Added Successfully.");
    }

    public void viewAllElectronics() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Electronics> list = session.createQuery("from Electronics", Electronics.class).list();

        if (list.isEmpty()) {
            System.out.println("No Electronics Found.");
        } else {
            list.forEach(System.out::println);
        }

        session.close();
    }

    public void viewAllClothing() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Clothing> list = session.createQuery("from Clothing", Clothing.class).list();

        if (list.isEmpty()) {
            System.out.println("No Clothing Found.");
        } else {
            list.forEach(System.out::println);
        }

        session.close();
    }

    public void viewAllFurniture() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Furniture> list = session.createQuery("from Furniture", Furniture.class).list();

        if (list.isEmpty()) {
            System.out.println("No Furniture Found.");
        } else {
            list.forEach(System.out::println);
        }

        session.close();
    }

    public void searchElectronics(int id) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Electronics e = session.get(Electronics.class, id);

        if (e != null) {
            System.out.println(e);
        } else {
            System.out.println("Electronics Not Found.");
        }

        session.close();
    }

    public void updateWarranty(int id, int years) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Electronics e = session.get(Electronics.class, id);

        if (e != null) {

            e.setWarrantyYears(years);

            session.merge(e);

            System.out.println("Warranty Updated Successfully.");

        } else {

            System.out.println("Electronics Not Found.");
        }

        tx.commit();
        session.close();
    }

    public void deleteClothing(int id) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Clothing c = session.get(Clothing.class, id);

        if (c != null) {

            session.remove(c);

            System.out.println("Clothing Deleted Successfully.");

        } else {

            System.out.println("Clothing Not Found.");
        }

        tx.commit();
        session.close();
    }
}