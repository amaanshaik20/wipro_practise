package com.wipro.casestudy;

//import java.sql.Date;
import java.time.LocalDate;

public class Student implements Comparable<Student>{
	private String name;
	private String address;
	private String courseRegistered;
	private LocalDate dateOfBirth;
	public Student() {
		// TODO Auto-generated constructor stub
	}
	
	public Student(String name, String address, String courseRegistered, LocalDate dateOfBirth) {
		super();
		this.name = name;
		this.address = address;
		this.courseRegistered = courseRegistered;
		this.dateOfBirth = dateOfBirth;
	}

	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getCourseRegistered() {
		return courseRegistered;
	}
	public void setCourseRegistered(String courseRegistered) {
		this.courseRegistered = courseRegistered;
	}
	public LocalDate getDateOfBirth() {
		return dateOfBirth;
	}
	public void setDateOfBirth(LocalDate dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return String.format("%-30s%-50s%-30s%-20s",name,address,courseRegistered,dateOfBirth);
	}
	
	@Override
	public int compareTo(Student o) {
		// TODO Auto-generated method stub
		return this.name.compareTo(o.name);
	}
	
}
