package GeneralProgram;

import java.util.Scanner;

public class SumOfAllOddNumbers {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		System.out.println("Please enter the numb");

		int num = scan.nextInt();

		int sum = 0;
		for (int i = 1; i <= num; i++) {

			if (i % 2 != 0) {

				// System.out.println(i);
				sum = sum + i;

			}

		}
		System.out.println("The sum of all odd num is " + sum);
	}

}
