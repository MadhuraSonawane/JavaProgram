package GeneralProgram;

import java.util.Scanner;

public class PrintWeekDay {

	public static void main(String[] args) {
		
		Scanner scan =new Scanner(System.in);
		
		System.out.println("please enter the number of day in week");
		
		int weekday=scan.nextInt();
		
		
		switch (weekday) {
		
		case 1:
		
		System.out.println("monday");
		
		break;
		
		case 2:
			
			System.out.println("tuesday");
			
			break;
		case 3:
			
			System.out.println("wedsday");
			
			break;
		case 4:
			
			System.out.println("thursday");
			
			break;
		case 5:
			
			System.out.println("friday");
			
			break;
		case 6:
			
			System.out.println("saturday");
			
			break;
			
          case 7:
			
			System.out.println("sunday");
			
			break;
			
			default:
				
				System.out.println("invalid input");
		
		}
		
		
		

	}

}
