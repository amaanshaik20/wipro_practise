package com.wipro.day8;
//6. Write a program that takes a String as input and 
//checks whether it is a valid IP address or not.
//A valid one consists of four numbers (0-255)
//separated by dots (.), with no leading zeros 
//(except 0 itself). Print "valid" or "invalid"

public class Assignment4 {
	public static void main(String[] args) {
		String ip_Address="192.158.1.38";
		String[] array=ip_Address.split("\\.");
		if(array.length!=4) {
			System.out.println("INVALID1");
			System.exit(0);
		}
		for(int i=0;i<array.length;i++) {
			if(Integer.parseInt(array[i])<0 || Integer.parseInt(array[i])>255) {
				System.out.println("INVALID2");
				System.exit(0);
			}
		}
		System.out.println("VALID");
	}
}
