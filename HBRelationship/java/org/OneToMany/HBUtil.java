package org.OneToMany;


import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HBUtil {

    private static final SessionFactory sessionFactory =
            new Configuration()
                    .configure("hibernate.cfg.xml")
                    .buildSessionFactory();

    public static SessionFactory getSesFac() {
        return sessionFactory;
    }
}