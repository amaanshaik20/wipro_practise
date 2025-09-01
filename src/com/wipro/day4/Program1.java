package com.wipro.day4;
class Book{
	String title;
	final String publisher;
	Book(){
		this.publisher="Orient LongMan";
	}
	Book(String title){
		this.title=title;
		this.publisher="Orient LongMan";
	}	
	public void getDetails() {		
		System.out.println(title+ " published by "+ publisher);
	}
}
 
class Paperback extends Book{
	public Paperback() {
		// TODO Auto-generated constructor stub
	}
	public Paperback(String title) {
		super(title);
	}
	public void getDetails() {
		System.out.println("The book "+title+ " published by "+ publisher);
	}	
}
public class Program1{
	public static void main(String[] args) {
		Paperback pb=new Paperback();
		pb.getDetails();
	}
}