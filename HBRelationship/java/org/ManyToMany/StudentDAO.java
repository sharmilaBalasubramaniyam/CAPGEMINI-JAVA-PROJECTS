package org.ManyToMany;


import org.ManyToMany.HBUtil;
import org.hibernate.Session;

public class StudentDAO {
	public void save() {
		Session ses=HBUtil.getSesFac().openSession();
		ses.beginTransaction();
		Course java=new Course("Java");
		Course spring=new Course("Spring");
		
		Student sharmila=new Student("Sharmila");
		Student mohan=new Student("Mohan");
		
	
		sharmila.addCourse(java);
		sharmila.addCourse(spring);
		mohan.addCourse(spring);
		
		ses.persist(sharmila);
		ses.persist(mohan);
		ses.persist(java);
		ses.persist(spring);
		ses.getTransaction().commit();
		ses.close();
		
		
	}
	public void retrieve() {
		Session ses=HBUtil.getSesFac().openSession();
		ses.beginTransaction();
		Student st=ses.get(Student.class, 1);
		System.out.println("Student Name : "+st.getName());
		for(Course c:st.getCourses()) {
			System.out.println("Course ID : "+c.getCourseId()+" "+"Course Name : "+c.getCourseName());
		}
		ses.getTransaction().commit();
		ses.close();
	}
	
	public void retrieveC() {
		Session ses=HBUtil.getSesFac().openSession();
		ses.beginTransaction();
		Course c=ses.get(Course.class, 1);
		System.out.println("Course Name : "+c.getCourseName());
		for(Student s:c.getStudents()) {
			System.out.println("Student Name :"+s.getName());
		}
		ses.getTransaction().commit();
		ses.close();
	}
	public void delete() {
		Session ses=HBUtil.getSesFac().openSession();
		ses.beginTransaction();
		Student st=ses.get(Student.class, 1);
		ses.remove(st);
		ses.getTransaction().commit();
		ses.close();
	}
	public void updateStudent() {
		Session ses=HBUtil.getSesFac().openSession();
		ses.beginTransaction();
		Student st=ses.get(Student.class, 2);
		if(st!=null) {
			st.setName("Mohana Prasath");
		}
		ses.getTransaction().commit();
		ses.close();
	}
	
	public void updateCourse() {
		Session ses=HBUtil.getSesFac().openSession();
		ses.beginTransaction();
		Course c=ses.get(Course.class, 2);
		if(c!=null) {
			c.setCourseName("Senior Java Developer");
		}
		ses.getTransaction().commit();
		ses.close();
	}
}
