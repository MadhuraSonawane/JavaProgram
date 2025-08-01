package com.Abstraction;

public class TestShape {

	public static void main(String[] args) {

		Circle cir = new Circle(5);
         Square squ = new Square(45);

		System.out.println(" area of circle :"+cir.calculateArea());
		System.out.println(" area of square :"+squ.calculateArea());

	}

}
