package com.wipro.day4;

import java.util.Scanner;

public class Main1 {
	public static void main(String[] args) {
		//ref var of super type
		Account ac=null;
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Savings,Demat");
		switch(sc.nextLine()) {
		case "s":
			ac=new Savings("00200452","Abc");
			break;
		case "d":
			ac=new Demat("00300145","Xyz");
			break;			
		}
		System.out.println(ac.withdraw(25000.0));
//		System.out.println(ac);
		//ac.changePin();//compile time error
		if(ac instanceof Savings) {
			Savings sa=(Savings)ac;
//			System.out.println(sa);
			sa.changePin();
		}
		sc.close();//gc to collect the resource allocated to Scanner class	
	}
}
