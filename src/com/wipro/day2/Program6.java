package com.wipro.day2;

import java.util.Scanner;

public class Program6 {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine().trim();
		if(s.equals("")||s.equals(" ")) {
			System.out.println("NO String");
		}else {
			String st[]=s.trim().split("\\s+");
			System.out.println(st.length);
		}
		
	}

}
