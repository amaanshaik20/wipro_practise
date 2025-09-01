package com.wipro.day3;

import java.util.ArrayList;

public class Main {
	static void print(Student obj) {
		
		if(obj.laptop!=null) {
			System.out.println(obj.name+" has a laptop "+obj.laptop.getModel() +" with "+obj.laptop.getHardDisk());
		}else {
			System.out.println(obj.name+" dont have laptop");
		}
	}
	public static void main(String[] args) {
		Student student=new Student("amaan", 22);
		Student student1=new Student("waseem", 23, new Laptop("asus", 512));
		Student student2=new Student("Mohammed",21,new Laptop("lenovo", 256));
		ArrayList<Student> list=new ArrayList<Student>();
		list.add(student);
		list.add(student1);
		list.add(student2);

		for(Student x:list) {
			print(x);
		}
	}
}
