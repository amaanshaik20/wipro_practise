package com.wipro.casestudy;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
	static Scanner sc = new Scanner(System.in);
	private static void menu() {
		System.out.println("------------------------------------------------");
		System.out.println("Menu");
		System.out.println("1. add a new student");
		System.out.println("2. print all students");
		System.out.println("3. print all students born in year");
		System.out.println("4. Print all the students of a particular course");
		System.out.println("5. Remove a student by student name");
		System.out.println("6. Remove all the students of a particular course");
		
		System.out.println("7. Generate summary state wise");
		
		System.out.println("8. Generate summary course wise");
		System.out.println("------------------------------------------------");
	}
	public static void choices(int ch) {
		StudentBO studentbo = new StudentBO();
		switch (ch) {
		case 1:
			System.out.println("ENTER STUDENT: [name,address,course,dob[dd-mm-yyyy]]");
			String s = sc.nextLine();
			studentbo.addStudent(s);
			break;
		case 2:
			System.out.println("The List Of Students Are: ");
			studentbo.printAllStudents();
			break;
		case 3:
			System.out.println("Enter year to get students: ");
			String year=sc.nextLine();
			studentbo.printStudentBornInYear(year);
			break;
		case 4:
			System.out.println("Enter course to get students: ");
			String course=sc.nextLine();
			studentbo.printStudentByCourse(course);
		case 5:
			System.out.println("Enter name to get deleted: ");
			String name=sc.nextLine();
			studentbo.removeStudentByName(name);
			break;
		case 6:
			System.out.println("Enter course name to delete all students");
			String course1=sc.nextLine();
			studentbo.removeStudentByCourse(course1);
			break;
		case 7:
			Map<String,Integer> map= studentbo.generateMapBasedOnState();
			map.forEach((k,v)->System.out.println(k+" : "+v));
			break;
		case 8:
			Map<String, List<String>> map1=studentbo.generateMapBasedOnCourse();
			map1.forEach((k,v)->System.out.println(k+" : "+v));
			break;
		default:
			return;
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("ENTER NO OF STUDENTS:: ");
		
		StudentBO studentbo = new StudentBO();
		int n = Integer.parseInt(sc.nextLine());
		System.out.println("ENTER STUDENTS: [name,address,course,dob[dd-mm-yyyy]]");
		for (int i = 0; i < n; i++) {
			System.out.println("STUDENT " + (i + 1));
			String s = sc.nextLine();
			studentbo.addStudent(s);
		}
		while (true) {
			menu();
			System.out.print("SELECT UR CHOICE: ");
			int ch = Integer.parseInt(sc.nextLine());
			choices(ch);
		}

	}

}
