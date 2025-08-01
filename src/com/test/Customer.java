package com.test;

public class Customer {

	public static void main(String[] args) {
	
		Bankaccount bank = new Bankaccount("11223n","madhurashinde");
		bank.depositeMoney(100);
		System.out.println(bank.withdraw(200));
		bank.depositeMoney(-40);
		bank.withdraw(0);
	}

}
