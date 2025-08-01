package GeneralProgram;

public class AccessModifier {
	
 protected void substraction() {
		
		int a=12;
		int b=23;
		
		int result=b-a;
		System.out.println(result);
	}

 public static void main(String[] args) {
		
	 AccessModifier ob = new AccessModifier();
	 ob.substraction();
		
	}
	
}
