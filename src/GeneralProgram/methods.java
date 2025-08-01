package GeneralProgram;

public class methods {
	
	 int x=29;
	 static int y=23;
	 
	public static void addition() {
			int a=12;
			int b=23;
			
			int result=a+b;
			System.out.println(result);
			
		}
	
      private void division() {
		
		int a=1234;
		int b=24;
		
		int result=a/b;
		System.out.println(result);
			
	}
      
	  public static void main(String[] args) {
		
        methods obj =new methods();
	    System.out.println(obj.x);
		System.out.println(y);
		 methods.addition();
		obj.division();
	
		AccessModifier test = new AccessModifier();
		test.substraction();
	}
	
}

