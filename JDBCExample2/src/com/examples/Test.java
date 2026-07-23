package com.examples;

import java.time.LocalDate;

public class Test {
    public static void main(String[] args) {
        Employee emp1 = new Employee(
                101,
                "Sharmila",
                "HR",
                LocalDate.of(2024, 12, 21),
                LocalDate.of(2026, 11, 14),
                35000.00);
        Employee emp2 = new Employee(
                102,
                "Mohan",
                "HOD",
                LocalDate.of(2024, 12, 21),
                LocalDate.of(2026, 11, 14),
                45000.00);
        EmployeeDAO ep = new EmployeeDAO();
        ep.insert(emp1);
        ep.insert(emp2);
        System.out.println("------------");
        for(Employee emp : ep.retrieve()) {
            System.out.println(emp.getId()+" "
                    +emp.getName()+" "
                    +emp.getDesignation()+" "
                    +emp.getDob()+" "
                    +emp.getDoj()+" "
                    +emp.getSalary());
        }
        System.out.println("----------------------");
        Employee e = ep.retrieve(102);
        if(e != null) {
            System.out.println(e.getId()+" "
                    +e.getName()+" "
                    +e.getDesignation()+" "
                    +e.getDob()+" "
                    +e.getDoj()+" "
                    +e.getSalary());
        }
        else {
            System.out.println("Employee not found");
        }
        Employee emp3 = new Employee(
                103,
                "Prakash",
                "BCA-HOD",
                LocalDate.of(2024, 12, 21),
                LocalDate.of(2026, 11, 14),
                50000);
        ep.updateEmployee(102, emp3);
        System.out.println("------------");
        for(Employee emp : ep.retrieve()) {
            System.out.println(emp.getId()+" "
                    +emp.getName()+" "
                    +emp.getDesignation()+" "
                    +emp.getDob()+" "
                    +emp.getDoj()+" "
                    +emp.getSalary());
        }
        ep.deleteEmployee(102);
        System.out.println("------------");
        for(Employee emp : ep.retrieve()) {
            System.out.println(emp.getId()+" "
                    +emp.getName()+" "
                    +emp.getDesignation()+" "
                    +emp.getDob()+" "
                    +emp.getDoj()+" "
                    +emp.getSalary());
        }
    }
}