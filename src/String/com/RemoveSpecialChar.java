package String.com;

public class RemoveSpecialChar {

	public static void main(String[] args) {
		
		
		String str ="helln#ff&&!@#$";
		
		
		System.out.println(str.replaceAll("[!@#$&]", " ")); //should write in [] 
		//str.replaceAll("[a-zA-Z0-9]", " ");
		
		
		

	}

}
