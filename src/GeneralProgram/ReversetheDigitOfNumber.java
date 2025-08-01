package GeneralProgram;

import java.util.Scanner;

public class ReversetheDigitOfNumber {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		System.out.println("please enter the number");

		int num = scan.nextInt();

		int digit = 0;
		int rev = 0;

		while (num > 0) {

			digit = num % 10;

			rev = rev * 10 + digit;

			num = num / 10;

		}
		System.out.print(rev);
	}

}
