package org.ManyToMany;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HBUtil {
	public static SessionFactory getSesFac() {
		return new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
	}
}
