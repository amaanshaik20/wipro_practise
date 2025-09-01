package com.wipro.day6;

public class Movie {
	String title;
	int rating;
	public Movie(String title, int rating) {
		super();
		this.title = title;
		this.rating = rating;
	}
	public Movie() {}
	
	
	@Override
	public String toString() {
		return String.format("%-17s%4d", title,rating);
	}
	
}
