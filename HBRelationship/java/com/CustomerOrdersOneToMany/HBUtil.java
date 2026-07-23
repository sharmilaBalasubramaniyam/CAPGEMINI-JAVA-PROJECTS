package com.CustomerOrdersOneToMany;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HBUtil {

    private static SessionFactory sessionFactory;

    static {
        sessionFactory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();
    }

    public static SessionFactory getSesFac() {
        return sessionFactory;
    }
}