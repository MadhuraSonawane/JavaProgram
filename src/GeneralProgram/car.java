package GeneralProgram;

public class car {
	
	int noOfwheel;
	String color;
	float maxSpeED;
	float currentFuelinLiters;
	int noOseat;
	
	
	public void drive() {
		
		System.out.println("car is driving");
		
		currentFuelinLiters--;
		
	}
	
	public void addFuel(float fuel) {
		
		currentFuelinLiters += fuel;
			
	}
	
	public float  GetCurrentFuelLevel() {
		
		return  currentFuelinLiters;
	}
	
	
}


