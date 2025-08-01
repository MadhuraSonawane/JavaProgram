package Inheritence;

public class Bank {

	int amt = 233;
	int wavl;
	int avl =7865;;

	public void deposite() {

		avl = avl + amt;

		System.out.println("total balnace after deposite " + avl);

	}

	public void Withdrwa() {

		wavl = avl - amt;

		System.out.println("total balnace after deposite " + wavl);

	}

}
