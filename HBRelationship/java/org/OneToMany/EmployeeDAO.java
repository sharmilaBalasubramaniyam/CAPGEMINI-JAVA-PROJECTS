package org.OneToMany;

import org.hibernate.Session;

public class EmployeeDAO {
	public void retrive() {
		Session ses=HBUtil.getSesFac().openSession();
		ses.beginTransaction();
		Department d=ses.get(Department.class, 2);
		for(Employee e:d.getEmployees()) {
			System.out.println(e.getEmpId()+" "+e.getEmpName()+" "+e.getSalary());
		}
		ses.getTransaction().commit();
		ses.close();
		}
	
	public void delete() {
	    System.out.println("Delete method started");

	    Session ses = HBUtil.getSesFac().openSession();
	    ses.beginTransaction();

	    Department d = ses.get(Department.class, 1);

	    if (d == null) {
	        System.out.println("Department not found");
	    } else {
	        System.out.println("Deleting Department : " + d.getDeptId());
	        ses.remove(d);
	    }

	    ses.getTransaction().commit();
	    ses.close();

	    System.out.println("Delete completed");
	}
	

	public void update() {
			Session ses=HBUtil.getSesFac().openSession();
			ses.beginTransaction();
			Department d=ses.get(Department.class, 2);
			if(d!=null) {
				d.setDeptName("HR");
			}
			ses.getTransaction().commit();
			ses.close();
			
	}

	
}
