package com.polymorphism;

class Shape{
	public void draw() {
		System.out.println("Drawing shape");
	}
}
class circle extends Shape {
	@ Override
	
	public void draw() {
		System.out.println("Drawing circle");
	}	
}
class Rectangle extends Shape { 
	@ Override
	
	public void draw() {
		System.out.println("Drawing Rectangle");
	}	
}

public class Methodoverriding {
	public static void main(String[] args) {
		Shape s1 = new circle();
		s1.draw();
		Shape s2 = new Rectangle();
		s2.draw();
		
		
	}

}


