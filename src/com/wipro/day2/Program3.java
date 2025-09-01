package com.wipro.day2;

import java.util.Scanner;

class Book{
	private String title;
	private String publisher;
	Book(String title,String publisher){
		this.title=title;
		this.publisher=publisher;
	}
	Book(String title){
		this.title=title;
		publisher="XYZ Publisher";
	}
	public String getTitle() {
		return title;
	}
	public String getPublisher() {
		return publisher;
	}
	
}


public class Program3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("is the publisher XYZ (y/n)");
		String ch=sc.nextLine();
		Book b;
		if(ch.equals("y")) {
			System.out.println("ENTER Title of book:");
			String title=sc.nextLine();
			b=new Book(title);
		}else {
			System.out.println("ENTER Title of book:");
			String title=sc.nextLine();
			System.out.println("ENTER Publisher of book:");
			String publisher=sc.nextLine();
			b=new Book(title,publisher);
		}
		print(b);

	}
	static void print(Book b) {
		System.out.println("Title: "+b.getTitle()+" \n"+"Publisher: "+b.getPublisher());
	}

}
