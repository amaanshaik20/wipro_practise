package com.wipro.day3;

import java.util.*;

//Abstract class Shape
abstract class Shape {
	Scanner scanner = new Scanner(System.in);
	float area;

	// Abstract methods
	abstract void acceptInput();

	abstract void calcArea();

	void dispArea() {
		System.out.print(area);
	}
}

//Subclass Square
class Square extends Shape {
	float side;

	@Override
	void acceptInput() {
		// Accept side from user
		side = scanner.nextFloat();
	}

	@Override
	void calcArea() {
		// Calculate area of square
		area = side * side;
	}
}

//Subclass Rectangle
class Rectangle extends Shape {
	float length, breadth;

	@Override
	void acceptInput() {
		// Accept length and breadth from user
		length = scanner.nextFloat();
		breadth = scanner.nextFloat();
	}

	@Override
	void calcArea() {
		// Calculate area of rectangle
		area = length * breadth;
	}
}

//Subclass Circle
class Circle extends Shape {
	float radius;

	@Override
	void acceptInput() {
		// Accept radius from user
		radius = scanner.nextFloat();
	}

	@Override
	void calcArea() {
		// Calculate area of circle
		area = (float) (Math.PI * radius * radius);
	}
}

//Main class
public class Main3 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		String str = scanner.nextLine();
		Shape shape = null;

		// Assign the correct shape based on input
		if (str.equalsIgnoreCase("Square")) {
			shape = new Square();
		} else if (str.equalsIgnoreCase("Rectangle")) {
			shape = new Rectangle();
		} else {
			shape = new Circle();
		}

		shape.acceptInput();
		shape.calcArea();
		shape.dispArea();

		scanner.close();
	}
}
