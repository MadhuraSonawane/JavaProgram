package GeneralProgram;

public class type_casting {
	
	static int var= 234; 

	static {
		
		System.out.println("this is a static block");
		
	}
	
	{
		
		System.out.println("this is instance block");
		
	}
	
	
	public static void main(String[] args) {
		
			int a=10;  int b=23;
			int x;
			char c='b';
			String name="Madhu";
			boolean Is_boolean =true;
		
			if(a<b) 
			{
				x=89;
				System.out.println("Hello1");
				System.out.println(name);
				System.out.println(type_casting.var);
			
			}
		       
			System.out.println("Hello3");
			
			System.out.println("Hello2");
			
		}
	
}

