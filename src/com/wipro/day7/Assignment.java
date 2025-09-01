package com.wipro.day7;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

class Methods {
	public List<String> convertToUpperCase(List<String> words) {
		List<String> list = words.stream().map(s -> s.toUpperCase()).sorted().collect(Collectors.toList());
		return list;
	}
	public void startsWithChar(List<String> words, char ch) {
		Set<String> collect = words.stream().filter(s -> s.startsWith(String.valueOf(ch))).collect(Collectors.toSet());
		System.out.println("words starts with " + ch + " are :");
		collect.forEach((s) -> System.out.print(s + " "));
	}

	public void sumOfAllOddNumbers(List<Integer> numbers) {
		int sum = numbers.stream().filter((n) -> n % 2 != 0).mapToInt(Integer::intValue).sum();
		System.out.println("Sum Of All Odd Numbers is " + sum);
	}

	public void joinNumbers(List<Integer> numbers) {
		String collect = numbers.stream().map((s) -> String.valueOf(s)).collect(Collectors.joining(","));
		System.out.println("Numbers after joining are " + collect);
	}

	
	

	
	int count = 0;
	public void countOfSuffix(List<String> words, String suffix) {
		Stream<String> filter = words.stream()
				.filter(s -> s.endsWith(String.valueOf(suffix)));
		filter.forEach((s) -> count++);
		System.out.println(count);

	}
	
	
	
}

public class Assignment {

	public static void main(String[] args) {
		Methods m = new Methods();

//		1st question
		List<String> words = Arrays.asList("apple", "banana", "carrot", "Beetroot");
		List<String> upperCaseList = m.convertToUpperCase(words);
		upperCaseList.forEach((s) -> System.out.println(s));
		System.out.println();

//		2nd question
		List<String> words1 = Arrays.asList("apple", "banana", "carrot", "beetroot");

		char ch = 'b';

		m.startsWithChar(words1, ch);
		System.out.println();
		System.out.println();

//		4th question
		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
		m.sumOfAllOddNumbers(numbers);

		System.out.println();

//		6th question
		m.joinNumbers(numbers);
		System.out.println();

		
		
//		7th question
		List<String> words2 = Arrays.asList("amaanis", "bananais", "carrot", "Beetrootis");

		String suffix = "is";
		m.countOfSuffix(words2, suffix);
		
		
		
		
		
		
		
//		5th question
		List<Integer> list=List.of(1,2,3,1,5,2,1,3,4);
		Stream<Integer> stream=list.stream();
		Map<Integer,Integer> map=new HashMap<>();
		stream.forEach((k)->map.put(k, (map.getOrDefault(k, 0)+1)));
		System.out.println(map);
		map.forEach((k,v)->System.out.println(k+" -> "+v));	
		
		
//		3rd question
		
		 List<String> words3 = List.of("amaan", "mahaboobi", "hussain", "sheru", "gowda");
		 
		 Optional<String> longestWord=words3.stream()
	                .max((word1, word2) -> Integer.compare(word1.length(), word2.length()));
		 
		 System.out.println(longestWord.get());
	}

}
