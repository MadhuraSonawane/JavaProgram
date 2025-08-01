package GeneralProgram;

public class Block {
	
	int y=244;  //can create many instances or copies in memory
	
	static int x=23; //only one copy in memory
	
	static{

		System.out.println("hi"); //this is static block
		          
		//this block is executed when class is load and their is no need of 
		//instance creation
		
	}
	
	{

		System.out.println("I am the instance block");  //this block is instance
		//this block will executed after creating the instance only.
		
	}
	
	public static void main(String[] args) {

		System.out.println("I am the local block");
		
		Block name = new Block();
		
	    System.out.println(Block.x);
	
	    System.out.println(name.y);
	

}
}

