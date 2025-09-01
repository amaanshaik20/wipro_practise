package com.wipro.day6;

import java.util.HashMap;
import java.util.Scanner;

public class Beta {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("ENTER NAMES SEPERATED BY SPACE: ");
		String s[]=sc.nextLine().split(" ");
		HashMap<Character, Integer> map=new HashMap<Character, Integer>();
		for(int i=0;i<s.length;i++) {
			int c=map.getOrDefault(s[i].charAt(0), 0);
			map.put(s[i].charAt(0), c+1);
		}
//		System.out.println(map);
		map.forEach((k,v)->System.out.println(k+" -> "+v));	
	}
}
