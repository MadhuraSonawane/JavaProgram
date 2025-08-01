package String.com;

public class CaptalisedFirstLetter {

	public static void main(String[] args) {

		String ex = "i am madhura";
		
		String ResSrting= " ";

		String[] arr = ex.split(" ");

		for (int i = 0; i < arr.length; i++) {
			
			char c= arr[i].charAt(0);

			String c1= String.valueOf(c).toUpperCase();
			
			String sub= arr[i].substring(1);
			
			ResSrting += c1+sub+" ";
			
			
		}
		
		System.out.println(ResSrting.trim());

	}

}
