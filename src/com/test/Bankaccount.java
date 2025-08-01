package com.test;

class Bankaccount {

	private String accountNumber;
	private String accountHolderName;
	private double balance;

	public Bankaccount(String accountNumber,String accountHolderName) {
		
		this.accountHolderName=accountHolderName;
		this.accountNumber=accountNumber;
		
	}
	public double withdraw(double money) {

		if (money <= 0) {
			System.out.println("invalid withdrwal");
		
		} else if(balance >= money) {
			balance -= money;

		} else {

			money = balance;
			balance = 0;
		}

		return money;
	}

	public void depositeMoney(double money) {
		if (money <= 0) {

			System.out.println("invalid deposite");

		} else {
			balance += money;
		}
	}
}