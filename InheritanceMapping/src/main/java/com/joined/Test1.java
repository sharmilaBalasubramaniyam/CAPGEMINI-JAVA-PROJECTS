package com.joined;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.mapped.HBUtil;

public class Test1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee e=new Employee("Sharmila");
		RegEmployee re=new RegEmployee(50000,"Mohan");
		ContractEmployee ce=new ContractEmployee("Mola",10000,40);
		
		Session ses=HBUtil.getSessionFactory().openSession();
		Transaction tr=ses.beginTransaction();
		ses.persist(e);
		ses.persist(re);
		ses.persist(ce);
		tr.commit();
		ses.close();	
	}

}
