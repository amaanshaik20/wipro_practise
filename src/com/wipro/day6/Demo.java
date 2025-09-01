package com.wipro.day6;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> list = new ArrayList<>();

		list.add(5);
		list.add(7);
		list.add(6);

//		 LinkedList<Integer> list=new LinkedList<>(Arrays.asList(5,6,7));
		// to traverse the list
		Iterator<Integer> ref = list.iterator();
		 System.out.println(ref);
		 System.out.println(ref.next());
		 System.out.println("----");
		while (ref.hasNext()) {
			System.out.println(ref.next());
		}
		// list.remove(6);
//		System.out.println(list);
	}

}
