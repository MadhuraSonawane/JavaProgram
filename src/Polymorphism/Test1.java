package Polymorphism;

public class Test1 extends MethodOverloading {
	
	public void addition(int a) {
	
	System.out.println(a);
	
	}

		public static void main(String[] args) {
			MethodOverloading over = new MethodOverloading();
			
			Test1 t = new Test1();
			over.addition(3, 7);
			t.addition(0);
			t.addition(0, 0, 0);
			
			

			
		}
		}


