package com.wipro.day6;

import java.util.ArrayList;
import java.util.Collections;

public class Demo1 {
	public static void main(String[] args) {
		ArrayList<Book> books=new ArrayList<>();
		Book book1=new Book("Core Java",556,8);
		Book book2=new Book("Let Us C",320,2);
		Book book3=new Book("Python",423,10);
		
		books.add(book1);
		books.add(book2);
		books.add(book3);
		
		Collections.sort(books);
//		System.out.println(books);
		for(Book x:books) {
			System.out.println(x);
		}
		
	}
}
