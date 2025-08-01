package GeneralProgram;

import java.util.Scanner;

public class PowerOfNumber {

	public static void main(String[] args) {
		
		
		Scanner scan = new Scanner(System.in);
		System.out.println("pls enter the number");
		
		int num = scan.nextInt();
		System.out.println("pls enter the exponent");
		
		int expo =scan.nextInt();
		
		int result = 1;  //2 ,2
		
		for (int i = 1; i <= expo; i++) {
			
			result=result*num;
			
		}
		System.out.println(result);

	}

}
