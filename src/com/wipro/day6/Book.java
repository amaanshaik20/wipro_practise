package com.wipro.day6;

public class Book implements Comparable<Book>{
	public String title;
	public double price;
	public int edition;
	public Book(String title,double price, int edition) {
		this.title=title;
		this.price=price;
		this.edition=edition;
	}
	public Book() {
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return title+" | "+price+" | "+edition;
	}
	@Override
	public int compareTo(Book book) {
		// TODO Auto-generated method stub
//		return this.title.compareTo(book.title);
//		return Double.compare(this.price, book.price);
		return Integer.compare(this.edition, book.edition);
	}
	
}
