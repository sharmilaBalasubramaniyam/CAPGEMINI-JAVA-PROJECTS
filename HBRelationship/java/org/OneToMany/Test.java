package org.OneToMany;

import org.hibernate.Session;

public class Test {

    public static void main(String[] args) {

        Session ses = HBUtil.getSesFac().openSession();

        ses.beginTransaction();

        // Create Employees
        Employee emp1 = new Employee("Thanvika", 950000);
        Employee emp2 = new Employee("Valan", 74000);
        Employee emp3 = new Employee("Balajii", 78000);

        // Create Department
        Department dept = new Department("IT");

        // Add Employees to Department
        dept.getEmployees().add(emp1);
        dept.getEmployees().add(emp2);
        dept.getEmployees().add(emp3);

        // Save Department
        ses.persist(dept);

        ses.getTransaction().commit();

        System.out.println("Department and Employees Saved Successfully.");

        ses.close();
        
        EmployeeDAO dao=new EmployeeDAO();
        dao.retrive();
        dao.delete();
        dao.update();
        
        HBUtil.getSesFac().close();
    }
}