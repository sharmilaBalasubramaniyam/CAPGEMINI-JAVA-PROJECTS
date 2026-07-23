package com.tableperclass;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.util.HibernateUtil;

public class ProductDAO {

    public void addElectronics(Electronics electronics) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = session.beginTransaction();

        session.persist(electronics);

        transaction.commit();
        session.close();

        System.out.println("Electronics Added Successfully.");
    }

    public void addClothing(Clothing clothing) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = session.beginTransaction();

        session.persist(clothing);

        transaction.commit();
        session.close();

        System.out.println("Clothing Added Successfully.");
    }

    public void addFurniture(Furniture furniture) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = session.beginTransaction();

        session.persist(furniture);

        transaction.commit();
        session.close();

        System.out.println("Furniture Added Successfully.");
    }

    public void viewAllProducts() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Product> query = session.createQuery("from Product", Product.class);

        List<Product> products = query.list();

        if (products.isEmpty()) {
            System.out.println("No Products Found.");
        } else {
            for (Product product : products) {
                System.out.println(product);
            }
        }

        session.close();
    }

    public void searchProduct(int id) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Product product = session.get(Product.class, id);

        if (product != null) {
            System.out.println(product);
        } else {
            System.out.println("Product Not Found.");
        }

        session.close();
    }

    public void updateWarranty(int id, int newWarranty) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = session.beginTransaction();

        Electronics electronics = session.get(Electronics.class, id);

        if (electronics != null) {

            electronics.setWarrantyYears(newWarranty);

            transaction.commit();

            System.out.println("Warranty Updated Successfully.");

        } else {

            System.out.println("Electronics Product Not Found.");

            transaction.rollback();
        }

        session.close();
    }

    public void deleteClothing(int id) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = session.beginTransaction();

        Clothing clothing = session.get(Clothing.class, id);

        if (clothing != null) {

            session.remove(clothing);

            transaction.commit();

            System.out.println("Clothing Deleted Successfully.");

        } else {

            System.out.println("Clothing Product Not Found.");

            transaction.rollback();
        }

        session.close();
    }
}