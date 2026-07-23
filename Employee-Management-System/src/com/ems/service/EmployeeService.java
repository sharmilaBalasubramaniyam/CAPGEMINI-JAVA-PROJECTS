package com.ems.service;

import java.util.ArrayList;
import java.util.List;

import com.ems.model.Employee;

public class EmployeeService {


private List<Employee> employees = new ArrayList<>();

public void addEmployee(Employee employee) {
    employees.add(employee);
}

public void displayEmployees() {

    for(Employee emp : employees) {

        emp.displayBasicInfo();
        System.out.println("Salary : " + emp.calcSalary());

        System.out.println("----------------------------------");
    }
}

public void updateName(int empId, String name) {

    for(Employee emp : employees) {

        if(emp.getEmpId() == empId) {

            emp.setEmpName(name);

            System.out.println("Name Updated Successfully");

            return;
        }
    }

    System.out.println("Employee Not Found");
}

public void totalSalaryExpense() {

    double total = 0;

    for(Employee emp : employees) {

        total += emp.calcSalary();
    }

    System.out.println("Total Salary Expense : " + total);
}

public void deleteEmployee(int empId) {

    Employee removeEmp = null;

    for(Employee emp : employees) {

        if(emp.getEmpId() == empId) {

            removeEmp = emp;
            break;
        }
    }

    if(removeEmp != null) {

        employees.remove(removeEmp);

        System.out.println("Employee Deleted");
    }
    else {

        System.out.println("Employee Not Found");
    }
}

public void searchEmployee(int empId) {

    for(Employee emp : employees) {

        if(emp.getEmpId() == empId) {

            emp.displayBasicInfo();
            return;
        }
    }

    System.out.println("Employee Not Found");
}


}
