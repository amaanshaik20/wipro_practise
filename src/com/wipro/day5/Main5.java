package com.wipro.day5;

import java.util.Scanner;
class Book {
	String title;
	String author;
	int price;
}
public class Main5 {
	static void print(Book book) {
		System.out.println(book.title + " costs Rs." + book.price);
	}
 
	public static void main(String[] args) {
		Book book = new Book();
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter book title");
		book.title = scan.nextLine();
		System.out.println("Enter author name");
		book.author = scan.nextLine();
		while (true) {
			try {
				System.out.println("Enter price");
				int price = Integer.parseInt(scan.nextLine());
				if (price < 0)
					throw new NegativePriceException("Invalid price...re-enter");
				else {
					book.price = price;
					break;
				}
			}catch(NegativePriceException e) {
				System.out.println(e.getMessage());
			}
			catch (Exception e) {
				System.out.println(e.getMessage());
			}
		}
		print(book);
		scan.close();
	}
 
}