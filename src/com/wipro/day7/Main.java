package com.wipro.day7;

import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {

	public static void main(String[] args) {
//		List<Integer> lst=Arrays.asList(5,8,12,13,20);
		List<Integer> lst = List.of(5, 8, 12, 13, 20);

//		List<Integer> lst=new ArrayList<Integer>();
//		lst.add(5);
//		lst.add(22);
//		lst.add(12);
//		lst.add(18);
//		lst.add(2);
//		lst.add(1);

		Stream<Integer> stream = lst.stream();

//		stream.distinct()
//			.filter((k)->k%2==0)
//			.sorted()
//			.forEach((k)->System.out.println(k+" "));

//		stream.distinct().filter((k) -> {
//			System.out.println("print " + k);
//			return k % 2 == 0;
//		}).sorted().forEach((k)->System.out.println(k+" "));

		
		Set<Integer> set = stream				
				.filter((k) -> k % 2 == 0)
				.sorted()
				.collect(Collectors.toCollection(()->new TreeSet<Integer>()));			
		System.out.println(set.getClass());
		System.out.println(set);
		
		
//		Set<Integer> set = stream				
//				.filter((k) -> k % 2 == 0)
//				.sorted()
//				.collect(Collectors.toSet());			
//		System.out.println(set.getClass());
//		System.out.println(set);
		
		
		
//		long count = stream.distinct()
//				.filter((k)->k%2==0)
//				.sorted()
//				.count();
//		System.out.println(count);
	}

}
