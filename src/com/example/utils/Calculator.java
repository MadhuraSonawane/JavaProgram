package com.example.utils;

import com.example.geomaetry.Circle;
import com.example.geomaetry.Reactangle;

public class Calculator {

	public static void main(String[] args) {

		Circle cir = new Circle(5);
		Reactangle rect = new Reactangle(10, 5);

		
		double Areaofcircle=Math.PI *Math.pow(cir.radius, 2);
		double AreaOFRectangle=rect.breadth*rect.lenth;
		
		System.out.println("Area of circle is "+Areaofcircle);
		System.out.println("Area of rectangle is "+AreaOFRectangle);
		
	}

}
