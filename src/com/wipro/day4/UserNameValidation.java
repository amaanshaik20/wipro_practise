package com.wipro.day4;

import java.util.Scanner;

public class UserNameValidation {
	public static boolean isValid(String s) {
		if(!Character.isAlphabetic(s.charAt(0))) {
			return false;
		}
		if(s.length()>9 || s.length()<5) {
			return false;
		}
		
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(!Character.isAlphabetic(ch)) {
				if((ch<'0'&&ch>'9')||ch!='_') {
					return false;
				}
			}
		}
		return true;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		System.out.println("ENTER USER NAME");
		String userName=sc.nextLine();
		System.out.println(isValid(userName));

	}

}
