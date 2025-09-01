package com.wipro.day4;
class Person{
	String name="Amaan";
	int age=22;
	public static void eats() {
		System.out.print("Amaan eats food");
	}
	
}
class Programmer extends Person{
	public static void eats() {
		System.out.println("Programmer eats food");
	}
}
public class Program2 extends Person{
	public static void main(String[] args) {
		Programmer p=new Programmer();
		
	}
}
