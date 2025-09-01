package com.wipro.day4;

import java.util.Scanner;

public class PhoneNumberValidation {
	
	public static boolean isValid(String phone) {
		
		if (phone.length() != 10) {
	        return false;
	    }
	    for (char c : phone.toCharArray()) {
	        if (!Character.isDigit(c)) {
	            return false;
	        }
	    }
		if(phone.startsWith("9")||phone.startsWith("8")||phone.startsWith("7")||phone.startsWith("6")) {
			return true;
		}
		return false;
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("ENTER PHONE NUMBER: ");
		String phone=sc.nextLine();
		System.out.println(isValid(phone));
	}

}
