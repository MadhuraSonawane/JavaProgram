package Singletone.com;

public class TestClass {

	public static void main(String[] args) {

		bank b1 = bank.getObject();
		bank b2 = bank.getObject();

		if (b1 == b2) {

			System.out.println("same"); // two diff objects but having same memory in singletone class

		}

	}

}
