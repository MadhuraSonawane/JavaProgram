package String.com;

public class FindDigitfromString {

	public static void main(String[] args) {

		String s = "testing123selenium45";

		String result = " ";

		for (int i = 0; i < s.length(); i++) {

			char c = s.charAt(i);

			if (Character.isDigit(c)) {

				result += c;  //result = result +c;
			}

		}
		System.out.println(result + " ");

	}
}
