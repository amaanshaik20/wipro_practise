package com.wipro.day7;

import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

public class Main1 {
	public static void main(String[] args) {
		/*Optional<String> first = Stream.of("oats","app","lem","lime","ora")
		.filter(s->{
//			System.out.println("print: "+s);
			return s.length()>4;
		})
//		.forEach((h)->System.out.println(h));
		.findFirst();
		if(first.isPresent()) {
			
			System.out.println(first.get());
		}else {
			System.out.println("NO MATCHING TERM");
		}*/
		
		
//		List<Integer> list=List.of(5,3,4,2,1);
//		int sum=list.stream().mapToInt(Integer::intValue).sum();
////		int sum=list.stream().mapToInt((k)->k.intValue()).sum();
//		System.out.println(sum);
		
		List<Integer> list=List.of(5,3,4,1,1,3);
		//sum of the numbers in the list using Stream API
		//intValue() | Returns the value of this Integer as an int.
		int sum=list
				.stream()
				.mapToInt(Integer::intValue)
				.sum();
		System.out.println(sum);
		//.mapToInt((k)->k.intValue())
		//Integer::intValue
		Set<Integer> set=list.stream()
				.collect(Collectors.toCollection(TreeSet::new));
		System.out.println(set);		
		//.collect(Collectors.toCollection(()->new TreeSet<>()));
		//TreeSet::new
		list.stream().forEach(System.out::println);
		//(k)->System.out.println(k)
		// System.out::println
	}
}
