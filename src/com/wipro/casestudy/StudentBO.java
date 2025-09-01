package com.wipro.casestudy;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class StudentBO {
	public static List<Student> studentList = new ArrayList<Student>();

	public void addStudent(String data) {
		/*
		 * Add the student to the list Use split() method if required
		 */
		String arrayData[] = data.split(",");
		Student student = new Student();
		
		student.setName(arrayData[0]);
		student.setAddress(arrayData[1]);
		student.setCourseRegistered(arrayData[2]);
		String dateStr = arrayData[3];
		
		DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		LocalDate date = LocalDate.parse(dateStr, inputFormatter);
		student.setDateOfBirth(date);
		studentList.add(student);
	}

	public void printAllStudents() {
		// Print All the students' details
		studentList.stream().forEach((s) -> System.out.println(s));
	}

	public void printStudentByCourse(String courseRegistered) {
		// Printing the student details with the specified course
		for (Student student : studentList) {
			if (student.getCourseRegistered().equals(courseRegistered)) {
				System.out.println(student);
			}
		}
	}

	public void printStudentBornInYear(String year) {
		// Printing the student details born in the year
		for (Student student : studentList) {
			String regYearArr[] = String.valueOf(student.getDateOfBirth()).split("-");
			String regYear = regYearArr[0];
			System.out.println(regYear);
			if (regYear.equals(year)) {
				System.out.println(student);
			}
		}
	}

	public void removeStudentByName(String studentName) {
		/*
		 * Remove a Student from the list by studentName If the specified studentName is
		 * not found, print "Student with <<name>> not found" If there are multiple
		 * students with same name, print “Deletion Not Allowed”
		 */
		for (Student student : studentList) {
			if (student.getName().equals(studentName)) {
				studentList.remove(student);
				System.out.println(studentName + " DELETED SUCCESS FULLY");
				break;
			}
		}
	}

	public void removeStudentByCourse(String courseRegistered) {
		/*
		 * Remove all the students from the list with the same course name If the
		 * specified course is not found, print "Student or course <<course>> not found"
		 */
		for (Student student : studentList) {
			if (student.getCourseRegistered().equals(courseRegistered)) {
				studentList.remove(student);
			}
		}
	}

	public Map<String, Integer> generateMapBasedOnState() {
		// Return map with Key as state name, Value as count of students from that state
		Map<String, Integer> map = new TreeMap<>();
		for (Student student : studentList) {
			int c = map.getOrDefault(student.getAddress(), 0);
			map.put(student.getAddress(), c + 1);
		}
		return map;
	}

	public Map<String, List<String>> generateMapBasedOnCourse() {
		/*
		 * Return map with Key as course name, Value as List of names of students
		 * pursuing that course
		 */
		Map<String, List<String>> map = new TreeMap<>();
		for (Student student : studentList) {
			map.putIfAbsent(student.getCourseRegistered(), new ArrayList<>());
			List<String> list = map.get(student.getCourseRegistered());
			list.add(student.getName());
		}
		return map;
	}
}
