package String.com;

public class ReverseEchWord {

	public static void main(String[] args) {

		String str = "java testing"; // take string

		String[] words = str.split(" "); // split into word

		String revserseString = " "; // take one string to crate new

		for (String w : words) { // for each to operate one word store that word in w

			String rev = " "; // take new

			for (int i = w.length() - 1; i >= 0; i--) {
				rev += w.charAt(i);

			}

			revserseString += rev;

		}

		System.out.println(revserseString + " ");

	}

}
