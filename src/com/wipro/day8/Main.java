package com.wipro.day8;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;

public class Main {
	public static void main(String[] args)  {
		LocalDate today=LocalDate.now();
		System.out.println(today);
		
		LocalDate date1=LocalDate.of(2025, 2, 21);
		System.out.println(date1);
		LocalDate date2=LocalDate.parse("2025-02-21");
		System.out.println(date2);
		LocalTime time=LocalTime.now();

		System.out.println(time);
		for(int i=0;i<5;i++) {
			
			
		}
		
		System.out.println(date1.isLeapYear());//boolean
		System.out.println(date1.isAfter(today));//boolean
			Period p=Period.between(date1, today);
			System.out.println(p);
		LocalDate date4=LocalDate.parse("2025-02-21");//yyyy-MM-dd
		System.out.println(date4);
		LocalDate date3=LocalDate.parse("21-03-2025",
				DateTimeFormatter.ofPattern("dd-MM-yyyy"));
		System.out.println(date3);
		System.out.println(today.getDayOfWeek());
		DateTimeFormatter dtf=DateTimeFormatter.ofPattern("dd MMM yyyy, EEE");
		String day=dtf.format(date3);
		System.out.println(day);
	}
}
