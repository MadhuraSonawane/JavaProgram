package GeneralProgram;

import java.util.Scanner;

public class StringPalindrome {

	public static void main(String[] args) {
		
       Scanner scan =new Scanner(System.in);
		
		System.out.println("please enter the string to be checked");
		
		String str=scan.next();
		
		StringPalindrome str1= new StringPalindrome();
		
		boolean result=str1.isPalindrome(str);
		
		if(result) {
			
			System.out.println("palindrome");
		}else {
			
			System.out.println("not palindrome");
			}
		}
	
	
	
	public boolean isPalindrome(String str) {
		
		if(str.length()<1) { 
			return true;
		}
		int lastPos = str.length()-1; //madam
		if(str.charAt(0) != str.charAt(lastPos)) {
			
			return false;
		}
		
		return true;
		
	}

}
