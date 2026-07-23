package com.bank;

public class Test {
	public static void main(String[] args) {
		BankService service=new BankService();
		service.transferMoney(1001,1002,5000);
	}
}
