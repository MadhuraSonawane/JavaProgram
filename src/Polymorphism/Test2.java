package Polymorphism;

public class Test2 extends MethodOveriding {

public void show() {
		
		System.out.println(" 1 overriding");
		
	}
 
 void show1() {
		System.out.println(" show1 menthod overriding");
		
		
	}
  void show2() {
	
	
	System.out.println(" 3");
}
	
  
  
 
 public static void main(String[] args) {
	 
	 Test2 t = new Test2();
	 
	 
	 t.show();
	 t.show1();
	 
	
}
}
