package GeneralProgram;

import java.util.Scanner;

public class PasswordChecker {
	
	public static void main(String [] args) {
		
		String name_password;
		String Validpassword ="madhura";
       
		Scanner scan =new Scanner(System.in);
		
		do {
			 
			System.out.println("please enter the password");
			
			 name_password =scan.next();
			System.out.println(name_password);
			
			}while(Validpassword !=(Validpassword)); //use euals methos
		
		
		System.out.println("You have entered valid password");
  
}
	
		
	}





