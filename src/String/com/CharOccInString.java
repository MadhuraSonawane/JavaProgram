package String.com;

import java.util.Scanner;

public class CharOccInString {

	public static void main(String[] args) {

		String Str = "Testinggshastra";

		Scanner scan = new Scanner(System.in);

		System.out.println("pls enter the char which you want to count");

		int count = 0;

		char ch = scan.next().charAt(0);

		char[] arr = Str.toCharArray();

		for (int i = 0; i < arr.length; i++) {

			if (arr[i] == ch) {

				count++;
			}

		}
		System.out.println("count: "+count);

	}
}
