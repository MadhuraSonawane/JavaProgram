package com.intefaceinAbstraction;

public abstract class Bird implements Flyable{

	 final String breed;

	public Bird(String breed) {
		
		this.breed = breed;
	}

	public String getBreed() {
		return breed;
	}

	public abstract void fly();
	
	

}
