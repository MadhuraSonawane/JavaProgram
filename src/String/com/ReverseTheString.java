package String.com;

public class ReverseTheString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str = "hello sir"; // approch1

		char[] chArr = str.toCharArray();

		for (int i = chArr.length - 1; i >= 0; i--) {

			System.out.print(chArr[i]);

		}

		for (int i = str.length() - 1; i >= 0; i--) { // approch2

			System.out.print(str.charAt(i));

		}

		StringBuffer sb = new StringBuffer(str); // approch3
		System.out.println(sb.reverse());

		StringBuilder sb1 = new StringBuilder(str); // approch4

		System.out.println(sb1.reverse());

	}

}
