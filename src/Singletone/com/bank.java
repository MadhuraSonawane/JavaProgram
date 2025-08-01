package Singletone.com;

public class bank {

	private static bank mybank; // we have created instance of that class variable

	public static bank getObject() {

		return mybank;

	}
	
   static {
	   
		mybank = new bank();

	}
}
