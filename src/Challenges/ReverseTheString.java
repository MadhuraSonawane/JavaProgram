package Challenges;

import java.util.Scanner;

public class ReverseTheString {

	public static void reverseStringDemo(char ch[]) {

		for(int i=ch.length-1;i >= 0;i--) {  
	    	 
		   	  System.out.print(ch[i] +" ");
			
		}
		
	}

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		System.out.println("Please the String");

		String str = scan.nextLine();
		char[] ch = str.toCharArray(); // convert string into char array

		reverseStringDemo(ch); //method calling
	}

}
