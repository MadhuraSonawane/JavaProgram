package String.com;

public class StringBufferMethod {
	
	
	public static void main(String[] args) {
		
		StringBuffer test = new StringBuffer("testing shastra mumbai");
		
		
		//test.delete(0, 22);
		//System.out.println(test);
		
		test.replace(16, 22, "pune");
		System.out.println(test);
		
		test.reverse();
	
		System.out.println(test.reverse());
		
	}

}
