package com.Abstraction;

public class Circle extends Shape{
	
	private double radiusIncms;
	
	public Circle (double radiusIncms) {
		
		this.radiusIncms =radiusIncms;
	
	}
		
	public double getRadiusInCen() {
			return radiusIncms;
		
	}
	
	public double calculateArea() {
		// TODO Auto-generated method stub
		return Math.PI * Math.pow(radiusIncms, 2);
	}
		
	}

	


