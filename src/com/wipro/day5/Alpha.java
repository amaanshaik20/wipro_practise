package com.wipro.day5;

import java.util.Scanner;

public class Alpha {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		
		try {
			System.out.println("ENTER NUMBER 1:");
			int num1=Integer.parseInt(sc.nextLine());
			System.out.println("ENTER NUMBER 2:");
			int num2=Integer.parseInt(sc.nextLine());
			
			int quotient=num1/num2;
			System.out.println("Quotient: "+quotient);
		} catch (ArithmeticException e) {
			System.out.println(e.getMessage());
		} catch(NumberFormatException e) {
			System.out.println(e.getMessage());
		} catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
	}

}
