package com.ems.model;

public sealed abstract class Employee
        permits FullTimeEmployee, PartTimeEmployee, ContractEmployee {

    public int empId;
    public String empName;
    protected Department department;
    protected Address address;

    public Employee() {
    }

    public Employee(int empId, String empName,
                    Department department, Address address) {
        this.empId = empId;
        this.empName = empName;
        this.department = department;
        this.address = address;
    }

    public abstract double calcSalary();
    
    public int getEmpId() {
    		return empId;
    }
    
    public String getEmpName() {
    		return empName;
    }
    
    public Department getDepartment() {
    		return department;
    }
    
    public Address getAddress() {
    		return address;
    }
    
    public void setEmpName(String empName) {
        this.empName = empName;
    }
    

    public void displayBasicInfo() {
        System.out.println("Emp Id " + empId);
        System.out.println("Emp Name " + empName);
        System.out.println("Department " + department);
        System.out.println("Address " + address);
    }
}

