package com.examples;

import java.time.LocalDate;

public class Employee {
	private int id;
	private String name;
	private String designation;
	private LocalDate dob,doj;
	private double salary;
	
	public Employee() {
		
	}
	
	public Employee(int id, String name, String designation, LocalDate dob, LocalDate doj, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.designation = designation;
		this.dob = dob;
		this.doj = doj;
		this.salary = salary;
	}
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public String getDesignation() {
		return designation;
	}
	public LocalDate getDob() {
		return dob;
	}
	public LocalDate getDoj() {
		return doj;
	}
	public Double getSalary() {
		return salary;
	}
	
	
}
