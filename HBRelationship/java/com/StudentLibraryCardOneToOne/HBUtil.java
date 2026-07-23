package com.StudentLibraryCardOneToOne;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HBUtil {
	static SessionFactory getSesFac() {
		return new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
	}
}