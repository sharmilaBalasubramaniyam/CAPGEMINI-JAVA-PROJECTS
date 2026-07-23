package org.OneToOne;

import jakarta.persistence.*;

@Entity
@Table(name="studentrecords")
public class Student {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int roll;
	private String name;
	@OneToOne(cascade=CascadeType.ALL)//associativity
	@JoinColumn(name="card_id")
	private IdCard idCard;
	public Student() {
		super();
	}
	public Student(String name, IdCard idCard) {
		super();
		this.name = name;
		this.idCard = idCard;
	}
	public int getRoll() {
		return roll;
	}
	public void setRoll(int roll) {
		this.roll = roll;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public IdCard getIdCard() {
		return idCard;
	}
	public void setIdCard(IdCard idCard) {
		this.idCard = idCard;
	}
}
@Entity
class IdCard{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int cardId;
	private String cardNumber;
	public IdCard(String cardNumber) {
		super();
		this.cardNumber = cardNumber;
	}
	public IdCard() {
		super();
	}
	public int getCardId() {
		return cardId;
	}
	public void setCardId(int cardId) {
		this.cardId = cardId;
	}
	public String getCardNumber() {
		return cardNumber;
	}
	public void setCardNumber(String cardNumber) {
		this.cardNumber = cardNumber;
	}
	
}