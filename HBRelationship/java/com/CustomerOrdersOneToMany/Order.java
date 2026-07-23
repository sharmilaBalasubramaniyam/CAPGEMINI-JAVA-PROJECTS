package com.CustomerOrdersOneToMany;

import java.util.Date;

import jakarta.persistence.*;

@Entity
@Table(name="orders")
public class Order {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int ordId;
	private Date ordDate;
	private double totalAmount;
	@ManyToOne
	@JoinColumn(name="cust_id")
	private Customer customer;
	
	public Order() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Order(Date ordDate, double totalAmount) {
		super();
		this.ordDate = ordDate;
		this.totalAmount = totalAmount;
	}

	public int getOrdId() {
		return ordId;
	}

	public void setOrdId(int ordId) {
		this.ordId = ordId;
	}

	public Date getOrdDate() {
		return ordDate;
	}

	public void setOrdDate(Date ordDate) {
		this.ordDate = ordDate;
	}

	public double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}
	
	
	
	
}
