package com.wipro.day6;

import java.util.Scanner;
import java.util.TreeSet;

public class Demo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TitleComparator titleComparator=new TitleComparator();
		RatingComparator ratingComparator=new RatingComparator();
		
		Movie movie1=new Movie("Sanam Teri Kasam", 5);
		Movie movie2=new Movie("Pushpa 2", 1);
		Movie movie3=new Movie("Ashiqui", 2);
		Movie movie4=new Movie("Ek Tha Tiger", 2);
		
		TreeSet<Movie> set=null;
		
		Scanner sc=new Scanner(System.in);
		System.out.println("How do you want to compare");
		System.out.println("1. Rating");
		System.out.println("2. Title");
		int ch=sc.nextInt();
		if(ch==1) {
			set=new TreeSet<Movie>(ratingComparator);
		}else {
			set=new TreeSet<Movie>(titleComparator);
		}
		
		set.add(movie1);
		set.add(movie2);
		set.add(movie3);
		set.add(movie4);
		
		System.out.printf("%-17s%-7s\n","Movie","Rating");
		for(Movie x:set) {
			System.out.println(x);
		}
		
		
	}

}
