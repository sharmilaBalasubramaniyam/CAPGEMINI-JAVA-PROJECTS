package com.mapped;

import org.hibernate.Session;
import org.hibernate.Transaction;



public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Car car=new Car(4,"Tata",12000000);
		Bike bike=new Bike(45,"Yamaha",364874);
		Session session=HBUtil.getSessionFactory().openSession();
		Transaction tr=session.beginTransaction();
		session.persist(car);
		session.persist(bike);
		tr.commit();
		session.close();
	}

}
