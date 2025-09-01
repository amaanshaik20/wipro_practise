package com.wipro.day6;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class Assignment {
	static void findHighestFrequencyElements(List<Integer> numbers) {
		HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
		for (Integer x : numbers) {
			int c = map.getOrDefault(x, 0);
			map.put(x, c + 1);
		}
		Set<Integer> keys = map.keySet();
		int max = 0, max1 = 0;

		for (Integer key : keys) {
			int value = map.get(key);
			if (value > max) {
				max = value;
				max1 = key;
			}
		}
		List<Integer> lst=new ArrayList<Integer>();
		for(Integer key:keys) {
			int value=map.get(key);
			if(value==max) {
				lst.add(key);
			}
		}
		System.out.println(lst);
//		System.out.println(max1);
	}
	static void findHighestFrequencyElement(List<Integer> numbers) {
		HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
		for (Integer x : numbers) {
			int c = map.getOrDefault(x, 0);
			map.put(x, c + 1);
		}
		Set<Integer> keys = map.keySet();
		int max = 0, max1 = 0;
		
		for (Integer key : keys) {
			int value = map.get(key);
			if (value > max) {
				max = value;
				max1 = key;
			}
		}
//		System.out.println(lst);
		System.out.println(max1);
	}

	static void removeDuplicates(List<Integer> numbers) {
		Set<Integer> set = new LinkedHashSet<Integer>();
		set.size();
		for (Integer x : numbers) {
			set.add(x);
		}
		System.out.println(set);
	}

	static void freqWords(List<String> list) {
		LinkedHashMap<String, Integer> map = new LinkedHashMap<String, Integer>();
		for (String x : list) {
			int c = map.getOrDefault(x.toLowerCase(), 0);
			map.put(x, c + 1);
		}
		Set<String> keys = map.keySet();
		for (String key : keys) {
			int value = map.get(key);
			System.out.println(key + " -> " + value);
		}

	}

	static List<Integer> mergeLists(List<Integer> list1, List<Integer> list2) {
		List<Integer> list = new ArrayList<>();
		for (Integer x : list1) {
			list.add(x);
		}
		Collections.sort(list);
		return list;

	}
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> lst = Arrays.asList(1, 1,1, 2, 3, 4, 4, 2, 2);
		System.out.println("ORIGINAL LIST: " + lst);
		System.out.println();
//		-------------------------------
		System.out.println("LIST AFTER REMOVING DUPLICATES: ");
		removeDuplicates(lst);

		System.out.println();
//		--------------------------------
		
		
		System.out.println("MOST REPEATING NUMBER IN LIST: ");
		findHighestFrequencyElement(lst);
		System.out.println("MOST REPEATING NUMBERS IN LIST: ");
		findHighestFrequencyElements(lst);
//	----------------------------------
		System.out.println();
		System.out.println("FREQUENCY OF EACH WORD");
		List<String> lst1 = new ArrayList<String>();
		lst1.add("amaan");
		lst1.add("amaan");
		lst1.add("Amaan");
		lst1.add("java");
		lst1.add("python");
		freqWords(lst1);
		System.out.println();
//		--------------------------------

		List<Integer> lst2 = Arrays.asList(1, 1, 2, 3, 4, 4, 2, 2);
		List<Integer> lst3 = Arrays.asList(1, 1, 2, 3, 4, 4, 2, 2);
		List<Integer> mergedList = mergeLists(lst2, lst3);
		System.out.println("MERGED LIST: ");
		for (Integer x : mergedList) {
			System.out.print(x + " ");
		}

	}

}
