package GeneralProgram;

import java.util.Scanner;

public class PrimeNumberChecker {

	public static boolean isPrime(int num) { //num 5

		for (int i = 2; i < num; i++) {

			if (num % i == 0) {

				return false;
			}

		}

		return true;
	}

	public static void main(String[] args) {

		Scanner input = new Scanner(System.in);

		System.out.println("pls enter the num");

		int num1 = input.nextInt();

		boolean result = isPrime(num1);

		if (result) {
			System.out.println("this number is prime");
		} else {
			System.out.println("this number is not prime");
		}

	}

}
