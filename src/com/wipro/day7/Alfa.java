package com.wipro.day7;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.wipro.day6.Book;
public class Alfa {
	public static void main(String[] args) {
		ArrayList<Book> books=new ArrayList<>();
		Book book1=new Book("Core Java",556,8);
		Book book2=new Book("Let Us C",320,2);
		Book book3=new Book("Python",423,10);
		books.add(book1);
		books.add(book2);
		books.add(book3);
		List<Book> collect = books.stream().filter((b)->b.price>400.0).collect(Collectors.toList());
//		System.out.println(collect.toString());
//		collect.forEach(System.out::println);
		
		collect.forEach((s)->System.out.println(s));
		
	}
}
