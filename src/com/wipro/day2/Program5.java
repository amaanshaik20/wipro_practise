package com.wipro.day2;

import java.util.Scanner;

public class Program5 {
	public static  boolean containsOne(String s){
		int count=0;
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i)=='@') {
				count++;
			}
		}
		if(count==1) {
			return true;
		}
		return false;
	}
	public static  boolean twoCharacters(String s) {
		int count=0;
		int ind1=-1,ind2=-1;
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i)=='@') {
				ind1=i;
			}
			if(s.charAt(i)=='.') {
				ind2=i;
			}
		}
		if(ind2-ind1>2) {
			return true;
		}
		return false;
	}
	public static boolean validateEmail(String s) {
		if(!containsOne(s)) {
			return false;
		}
		if(s.startsWith("@")) {
			return false;
		}
		if(!twoCharacters(s)) {
			return false;
		}
		if(!(s.endsWith("com")||s.endsWith("in"))) {
			return false;
		}
		return true;
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("ENTER MAIL: ");
		String email=sc.nextLine(); 
		if(validateEmail(email)) {
			System.out.println("VALID");
		}else {
			System.out.println("Invalid");
		}
		
		
	}

}
