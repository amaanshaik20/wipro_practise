package com.wipro.day6;

import java.util.Comparator;

public class TitleComparator implements Comparator<Movie> {
	@Override
	public int compare(Movie o1, Movie o2) {
			return o1.title.compareTo(o2.title);
	}
	
}
