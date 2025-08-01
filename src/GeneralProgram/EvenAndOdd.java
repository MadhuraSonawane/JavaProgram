//2.Write a program to check whether a number is even or odd

package GeneralProgram;

import java.util.Scanner;

public class EvenAndOdd {

	public static void main(String[] args) {
		
      Scanner scan =new Scanner(System.in);
		
		System.out.println("pls enter the number");
		
		int number = scan.nextInt();
		   
		
	if(number % 2==0) {
		
		System.out.println("the number is even number");
		
	}

else {
	
	System.out.println("the number is odd number");

}
}
}
