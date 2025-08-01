package String.com;

public class FindandPrintDigit {

	public static void main(String[] args) {
		String s = "jav1selnium4567madhura23";

		String res = " ";

		for (int i = 0; i < s.length(); i++) {

			char c = s.charAt(i);

			if (Character.isDigit(c)) {

				res += c;
			}

		}
		System.out.println(res+" ");
	}

}
