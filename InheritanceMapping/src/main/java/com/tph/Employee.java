package com.tph;

import jakarta.persistence.*;
import jakarta.persistence.InheritanceType;


@Entity
@Inheritance(strategy=InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name="type")

public class Employee {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	private String name;
	
	public Employee() {
		// TODO Auto-generated constructor stub
	}
	public Employee(String name) {
		super();
		this.name = name;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	
}

@Entity
@DiscriminatorValue(value="reg")
class RegEmployee extends Employee{
	double salary;

	public RegEmployee() {
		
		// TODO Auto-generated constructor stub
	}


	public RegEmployee(double salary,String name) {
		super(name);
		this.salary = salary;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}
	
}


@Entity
@DiscriminatorValue(value="con")
class ContractEmployee extends Employee{
	private float paypercontract;
	private int contractPeriod;
	public ContractEmployee() {
	
	}
	public ContractEmployee(String name,float paypercontract,int contractPeriod) {
		super(name);
		this.paypercontract=paypercontract;
		this.contractPeriod=contractPeriod;
		// TODO Auto-generated constructor stub
	}
	public float getPaypercontract() {
		return paypercontract;
	}
	public void setPaypercontract(float paypercontract) {
		this.paypercontract = paypercontract;
	}
	public int getContractPeriod() {
		return contractPeriod;
	}
	public void setContractPeriod(int contractPeriod) {
		this.contractPeriod = contractPeriod;
	}
}
