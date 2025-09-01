package com.wipro.day6;

import java.util.Comparator;

public class RatingComparator implements Comparator<Movie> {
	@Override
	public int compare(Movie o1, Movie o2) {
		return Integer.compare(o2.rating, o1.rating);
	}

}
