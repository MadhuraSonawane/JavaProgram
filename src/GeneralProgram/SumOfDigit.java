//sum of digit of an integer


package GeneralProgram;

import java.util.Scanner;

public class SumOfDigit {

	public static void main(String[] args) {
		
		
		Scanner scan = new Scanner(System.in);
		System.out.println("please enter the number");
	
		int num=scan.nextInt();
		
		int integer=num;
		
	    int digit=0;
	    int sum=0;
	    
		while(num>0) {         // 234>0   rem=4
		
	    digit =num%10;       //4   3
        
	    sum=sum+digit;    
	  
	   num=num/10;    //23 //2
	  	   
	}
	
      System.out.println("The Sum of "+ integer +" is " +sum);
}
}
