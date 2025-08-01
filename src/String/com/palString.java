package String.com;

public class palString {
	// check if string is palindrome or not

	public static void main(String[] args) {

		String str = "madam";

		String rev = "";

		for (int i = str.length() - 1; i >= 0; i--) {

			rev = rev + str.charAt(i);

		}
		
		System.out.println(rev); //reverse string

		if (rev.equals(str)) {

			System.out.println("String is palindrome");

		} else {

			System.out.println("String is not palindrome");
		}

	}
}
