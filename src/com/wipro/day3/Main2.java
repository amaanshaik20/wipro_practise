package com.wipro.day3;

import java.util.Scanner;

class Vehicle {
	private String type;
	private int rentPerDay;

	public Vehicle(String type, int rentPerDay) {
		this.type = type;
		this.rentPerDay = rentPerDay;
	}
	public String getType() {
		return type;
	}
	public int getRentPerDay() {
		return rentPerDay;
	}
}
class Car extends Vehicle {
	
	public Car() {
		super("4 seater", 900);
	}
}

class SUV extends Vehicle {
	public SUV() {
		super("6 seater", 1500);
	}
}

public class Main2 {
	public static void show(Vehicle vehicle, int bookingDays) {
		int totalRent = vehicle.getRentPerDay() * bookingDays;
		System.out.println("Vehicle Type: " + vehicle.getType());
		System.out.println("Total Rent for " + bookingDays + " days: " + totalRent);
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Vehicle vehicle;
		System.out.println("Enter vehicle type (Car/SUV): ");
		String choice = sc.nextLine();
		if (choice.equalsIgnoreCase("Car")) {
			vehicle = new Car();
		} else if (choice.equalsIgnoreCase("SUV")) {
			vehicle = new SUV();
		} else {
			vehicle =null;
		}
		if(vehicle!=null) {

			
			System.out.println("Enter number of days you want: ");
			int bookingDays = sc.nextInt();
			show(vehicle, bookingDays);
			
		}else {
			System.out.println("NO VEHICLE SELECTED!");
		}
	}
}
