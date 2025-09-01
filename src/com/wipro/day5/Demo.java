package com.wipro.day5;

import java.util.ArrayList;
import java.util.List;

public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		ArrayList arl=new ArrayList();
//		arl.add("apple");
//		arl.add("orange");
//		arl.add("apple");		
//		arl.add(null);
//		System.out.println(arl);
//		
//		for(Object x:arl) {
//			System.out.println(x);
//		}
		
		List<Integer> list1=new ArrayList<>();
		list1.add(2);
		list1.add(5);
		list1.add(3);
		List<Integer> list2=new ArrayList<>();
		list2.add(6);
		list2.add(5); 
		list2.add(4);
		//set (union, intersection and minus)
		//list1.addAll(list2);
		//list1.retainAll(list2);
		list1.removeAll(list2);
		System.out.println(list1);
	}

}
