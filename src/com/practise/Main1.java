package com.practise;

public class Main1 {
	public static void main(String[] args) {
		Alpha a=Alpha.getInstance();
		System.out.println(a);
		Alpha b=Alpha.getInstance();
		System.out.println(b);
		
		Alpha.deleteInstance();
		
		Alpha c=Alpha.getInstance();
		System.out.println(c);
	}
}
