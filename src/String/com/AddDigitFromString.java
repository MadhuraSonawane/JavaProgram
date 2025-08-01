package String.com;

public class AddDigitFromString {

	public static void main(String[] args) {

		String str = "123amd";

		// String res1 = " ";

		int sum = 0;

		for (int i = 0; i < str.length(); i++) {

			char c = str.charAt(i);

			if (Character.isDigit(c)) {	

				sum += Integer.parseInt("" + c);

			}

		}

		System.out.print(sum);

	}
}