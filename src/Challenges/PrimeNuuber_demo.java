package Challenges;

import java.util.Scanner;

public class PrimeNuuber_demo {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		System.out.println("pls enter the num");
		
		int num = scan.nextInt();

		int count = 0; //
		
		for (int i = 2; i < num; i++) { //

			if (num % i==0) { //

				count++; 
				break;
			}

		}
		if (count ==0 ) {

			System.out.println("This is prime number");
			
		} else {
			System.out.println("This is not prime number");
	}

}
}
