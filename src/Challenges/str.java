package Challenges;

public class str {

	public static void main(String[] args) {
		String str = "Hello, World!";
		String str1 = "Hello, World!";

		System.out.println("Identity Hash Code: " + System.identityHashCode(str));
		System.out.println("Identity Hash Code: " + System.identityHashCode(str1));
      	System.out.println("Identity Hash Code: " + str.hashCode());
     	System.out.println("Identity Hash Code: " + str1.hashCode());
     	System.out.println(str == str1);

	}
}
