package GeneralProgram;

import java.util.Scanner;

public class MarksandGrade {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner (System.in);
		
		System.out.println("pls add the marks for physics");
		
		int physics = scan.nextInt();
		  
         System.out.println("pls add the marks for chemistry");
		
		int chemistry = scan.nextInt();

		 System.out.println("pls add the marks for Mathematics");
			
			int Mathematics = scan.nextInt();

		System.out.println("pls add the marks for Biology");
				
	int Biology = scan.nextInt();

	 System.out.println("pls add the marks for Computer");
					
	int Computer = scan.nextInt();
	

		int obtained =physics+chemistry+Mathematics+Biology+Computer;
		
		int Percentage= obtained *100/500;
		 
		System.out.println(Percentage +"%");
		
		if(Percentage >=90) {
			
			 System.out.println("Grade A");
			 
		}
		
		else if(Percentage >=80) {
			
			 System.out.println("Grade B");
			 
		}
		
		else if(Percentage >=90) {
			
			 System.out.println("Grade c");
			 
		}
		
		else if(Percentage >40) {
			
			 System.out.println("Grade D");
			 
		}
		
	}

}
