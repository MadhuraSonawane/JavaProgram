package hackerRank.com;

import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class StaticIntializer {
	static boolean flag;
	static int B, H;

	static {
		try {

			Scanner sc = new Scanner(System.in);
			System.out.println("pls enetr the value B");
			B = sc.nextInt();
			
			System.out.println("pls enter the value of H");
			H = sc.nextInt();

			// Check if both B and H are positive
			flag = B >= 0 && H >= 0;

			if (!flag)
				throw new Exception("Breadth and height must be positive");
		} catch (Exception e) {

			System.out.println(e);

		}
	}

	public static void main(String[] args) {
		if (flag) {
			int area = B * H;
			System.out.print(area);
		}

	}// end of main

}// end of class
