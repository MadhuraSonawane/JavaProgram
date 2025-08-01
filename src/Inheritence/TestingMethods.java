package Inheritence;

public class TestingMethods {

	public static void main(String[] args) {

		MethodsReturn m = new MethodsReturn();
		m.Addition();
		m.Addition(32, 67);
		
		
		int value = m.Addition1(10, 34);

		System.out.println(value);

		if (value > 0) {

			System.out.println("this value is positve");
		} else {
			System.out.println("valluse is negative");
		}
	}

}
