package GeneralProgram;

import java.util.Scanner;

public class fabonasi {

	
public static void main(String[] args) {
	


	Scanner scan = new Scanner(System.in);

	System.out.println("pls enter the num");
	int num = scan.nextInt();

	System.out.println("print the fabonacci series");
	Printfabonacci(num);
	}
	public static void Printfabonacci(int num){
		
		if (num < 0) return;
		System.out.println("0 ");
		if (num ==0) return;
		System.out.println("1 ");
		
		int first =0;
		int second = 1;
		
	  while (first +second <= num){
		  
		  int third = 	first + second;
		  System.out.print(third +" ");
	       first = second;
		   second = third;
		  
	  }
	}
	}	
