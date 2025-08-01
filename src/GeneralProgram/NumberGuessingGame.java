package GeneralProgram;

import java.util.Scanner;

public class NumberGuessingGame {

	public static void main(String[] args) {

		Scanner input = new Scanner(System.in);

		int num = 5, guess;

		System.out.println("Welcome to the number guessing game");

		do {

			System.out.println("Please enter the guessing number");

			guess = input.nextInt();

		} while (num != guess);

		System.out.println("you have successfully guess the num");

	}
}
