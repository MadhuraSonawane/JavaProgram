package hackerRank.com;
import java.io.*;
import java.util.*;

public class Stringpal {
	  
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
	    System.out.println("pls enter the string");
		String str = sc.next();

		Stringpal str1 = new Stringpal();

		String ns = str1.isPalindrome(str);
		if (str.equals(ns)) {

			System.out.println("yes");
		} else {

			System.out.println("No");
		}
	}
	
	String s ="";

	public String isPalindrome(String st) {

		for (int i = st.length() - 1; i >= 0; i--) {

			s= s+st.charAt(i);

		}
		return s;

	}

}
