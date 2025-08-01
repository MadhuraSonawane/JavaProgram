package GeneralProgram;

import java.util.Scanner;

public class PrintMonthNumber {

	public static void main(String[] args) {
		
Scanner scan =new Scanner(System.in);
		
		System.out.println("please enter the number of day in week");
		
		int month=scan.nextInt();
		
		
		switch (month) {
		
		case 1:
		
		System.out.println("jan");
		
		break;
		
		case 2:
			
			System.out.println("feb");
			
			break;
		case 3:
			
			System.out.println("mar");
			
			break;
		case 4:
			
			System.out.println("april");
			
			break;
		case 5:
			
			System.out.println("may");
			
			break;
		case 6:
			
			System.out.println("june");
			
			break;
			

		 case 7:
				
				System.out.println("july");
				
				break;
		 case 8:
				
				System.out.println("aug");
				
				break;
		 case 19:
				
				System.out.println("sep");
				
				break;
		 case 10:
				
				System.out.println("octo");
				
				break;
		 case 11:
				
				System.out.println("nov");
				
				break;
		 case 12:
				
				System.out.println("dec");
				
				break;
			default:
				
				System.out.println("invalid input");
		
		}
		
		
		

	}

}


