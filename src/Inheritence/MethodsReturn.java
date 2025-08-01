package Inheritence;

public class MethodsReturn {
	
	int a= 21;
	int b= 25;
	
	public void Addition() {
		
		int result = a+b;
		System.out.println(result);
		
	}
	
   public void Addition(int a, int b) {
		
		int result = a+b;
		System.out.println(result);
		
	}
   
   
   public int Addition1(int a ,int b) {
	   
	   int result =a+b;
	   
	   return result;
	    
   }

}
