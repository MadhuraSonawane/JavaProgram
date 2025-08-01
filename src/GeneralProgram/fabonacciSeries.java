package GeneralProgram;

import java.util.Scanner;

public class fabonacciSeries {

	public static void main(String[] args) {
	
		Scanner Scan = new Scanner(System.in);
		System.out.print("pls enter the number upto 3digit");
		
	int num=Scan.nextInt();
	
		int rem=0;
		int sum =0;
		
	while(num>0) {
		
		rem=num%10;
		
		sum=sum+(rem*rem*rem);	
		
		num=num/10;
	}
	
	System.out.print("Fabonacci :"+sum);

	}

}
