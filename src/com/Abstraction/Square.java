package com.Abstraction;

public class Square extends Shape{
	
	private double sideIncms;
	
	public Square(double sideIncms) {
		
		this.sideIncms = sideIncms;
		
	}
	

	@Override
	public double calculateArea() {
		// TODO Auto-generated method stub
		return sideIncms*sideIncms ;
	}
	
	
	
	}


