package String.com;

public class PrintASCIvalueOfstring {

	public static void main(String[] args) {

		int count1 = 0, count2 = 0, count3 = 0;

		String Str = "Madh678WGhuraZ";

		for (int i = 0; i < Str.length(); i++) {

			char c = Str.charAt(i);

			if (Character.isUpperCase(c)) {
				count1++;
			}
			if (Character.isLowerCase(c)) {
				count2++;

			}
			if (Character.isDigit(c)) {

				count3++;

			}

		}

		System.out.println(count1 + " is the count of uppercase ");
		System.out.println(count2 + " is the count of lowercase ");
		System.out.println(count3 + " is the count of digit");
	}
}
