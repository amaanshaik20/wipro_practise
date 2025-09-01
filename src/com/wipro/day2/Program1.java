package com.wipro.day2;
class Student{
	private String name;
	private int age;
	public Student() {
		// TODO Auto-generated constructor stub
		this.name=name;
		this.age=age;
	}
	void tellMe() {
		System.out.println(name+" "+age);
	}
	
}
public class Program1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s=new Student();
		s.tellMe();
		
	}

}
