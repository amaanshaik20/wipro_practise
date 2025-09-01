package com.wipro.day2;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		char ch='7';
		String resp=switch(ch) {
			case 'a','e','i','o','u':yield"vowel";
			case 'w','x','y','z':yield "not used much";
			case 'g','s','b','r':yield "too much used";	
			default:yield "don't know";
		};
		System.out.println(resp);
	}
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//		char ch='7';
//		String resp=switch(ch) {
//		case 'a','e','i','o','u'->"vowel";
//		case 'w','x','y','z'-> "not used much";
//		case 'g','s','b','r'-> "too much used";	
//		default-> "don't know";
//		};
//		System.out.println(resp);
//	}

}
