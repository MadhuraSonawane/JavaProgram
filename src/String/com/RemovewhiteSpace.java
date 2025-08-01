package String.com;

public class RemovewhiteSpace {

	public static void main(String[] args) {

		String str = "  ja dr erf gyyyuh  ";
		// str.trim() ; //inly remocve beore and after spc

		String str1 = str.replaceAll("\\s", ""); // "\\s" for spc

		System.out.println(str1);

	}

}
																						