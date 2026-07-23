package org.OneToOne;

import org.hibernate.Session;

public class Test {

	public static void main(String[] args) {
		Session ss=HBUtil.getSesFac().openSession();
		ss.beginTransaction();
		IdCard idCard=new IdCard("NECCS1234");
		Student student=new Student("Subha",idCard);
		ss.persist(student);
		ss.getTransaction().commit();
		ss.close();

	}

}