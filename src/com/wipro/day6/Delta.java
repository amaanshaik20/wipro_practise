package com.wipro.day6;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class Delta {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> list = Arrays.asList(56, 71, 16, 2, 48,7);
		// to traverse the list
		Iterator<Integer> ref = list.iterator();
		while (ref.hasNext()) {
			System.out.println(ref.next() + " " + ref.next());
		}
	}

}
