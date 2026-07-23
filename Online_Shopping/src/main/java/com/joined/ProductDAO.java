package com.joined;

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

    public void viewAllProducts() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Product> products =
                session.createQuery("from Product", Product.class).list();

        if (products.isEmpty()) {
            System.out.println("No Products Found.");
        } else {
            products.forEach(System.out::println);
        }

        session.close();
    }

    public void searchProduct(int id) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Product p = session.get(Product.class, id);

        if (p != null) {
            System.out.println(p);
        } else {
            System.out.println("Product Not Found.");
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