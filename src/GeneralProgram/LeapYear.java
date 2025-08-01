package GeneralProgram;

import java.util.Scanner;

public class LeapYear {

	public static void main(String[] args) {
		
			 Scanner input=new Scanner(System.in);
			 System.out.println("please enter the year");
			 
			 
			 int num =input.nextInt();
			 
			 
			 if((num % 4==0 ) && (num %  100 !=0 || num% 400==0)) {
				 
				 System.out.println("this is leap year");
				 
			 }
			 
			 else {
				 System.out.println("this is not leap year");
				  
			 }
	}

}
