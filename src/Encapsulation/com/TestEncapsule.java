package Encapsulation.com;

public class TestEncapsule {

	public static void main(String[] args) {
		
		GetterAndSetter GS = new GetterAndSetter();
		
		GS.setUsername("Admin");
		String myUser=GS.getUsername();
		
		System.out.println(myUser);
		
		
	}

}
