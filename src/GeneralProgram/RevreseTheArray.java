package GeneralProgram;

import java.util.Scanner;

public class RevreseTheArray {

	public static void main(String[] args) {
		
		Scanner scan =new Scanner(System.in);
		
		System.out.println("PLease enter the number in an array");
		
		int array[]=new int[5];
		
		for(int i=0;i<=array.length-1;i++) {
			
			 array[i]=scan.nextInt();
			
		}
		
		System.out.println("print the array");
		for(int i=0;i<=array.length-1;i++) {
			
			 System.out.println(array[i]);
			
		}
		System.out.println("reverse the array");
		
		for(int i=array.length-1;i>=0;i--) {
			
			 System.out.println(array[i]);
			
		}
		
		System.out.println("smallest number of an array");
		
		int temp=0;
		
		int smallestElemnt=array[0];
		
        for(int i=1;i<=array.length-1;i++) {
			
			if(array[i] > smallestElemnt) {
			
			 
			
		}
		
		
	
        }
	}
}


