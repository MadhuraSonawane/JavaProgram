package GeneralProgram;

import java.util.Scanner;

public class ArrayMaxNumber {

	public static void main(String[] args) {

		int array[] = new int[5];

		for (int i = 0; i <= array.length - 1; i++) {

			Scanner scan = new Scanner(System.in);

			System.out.println("pls enter the 5 input numbers");

			array[i] = scan.nextInt();

		}

		for (int i = 0; i <= array.length - 1; i++) {

			System.out.println(array[i] + " ");

		}

		System.out.println("find out the max number in array");

		int max = array[0];

		for (int i = 1; i < array.length; i++) {

			if (max < array[i]) {
				max = array[i];

			}

		}
		System.out.println(max);
	}
}
