package Challenges;

import java.util.Scanner;

public class CalculatorDemo {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter the two numbers");
		
		double num1 = scan.nextDouble();
		
		double num2 = scan.nextDouble();
		
		System.out.println("enter any operator (-,+,/,*) ");
		
		char ch = scan.next().charAt(0);
		
		double result = 0;
		
		switch (ch) {
		
		case '+':
			result= num1+num2;
			break;
			
		case '-':
			result= num1-num2;
			break;
			
			
		case '*':
			result= num1*num2;
			break;
			
		case '/':
			result= num1/num2;
			break;
		
		default :
			System.out.println("invalid input");
			
		
		}
		System.out.println(num1);
		System.out.println(num2);
		System.out.println(ch);
		System.out.println(result);
	}

}
