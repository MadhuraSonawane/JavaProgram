package String.com;

public class CreateNewString {

	public static void main(String[] args) {
		//swap case of string
		
		String str ="madhura SONAWANEv ijay";

		String s = "";

		for (int i = 0; i < str.length(); i++) {

			char c = str.charAt(i);

			if (Character.isUpperCase(c)) {

				s += Character.toLowerCase(c);

			} else if (Character.isLowerCase(c)) {

				s += Character.toUpperCase(c);

			} else {
				s += c;

			}

		}

		System.out.println("New string "+s);

	}

}
