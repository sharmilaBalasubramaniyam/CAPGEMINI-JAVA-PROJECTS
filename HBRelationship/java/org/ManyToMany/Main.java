package org.ManyToMany;

public class Main {
	public static void main(String[] args) {
		StudentDAO dao=new StudentDAO();
		dao.save();
		dao.retrieve();
		dao.retrieveC();
		dao.updateCourse();
		dao.updateStudent();
	}
}
