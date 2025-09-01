package com.wipro.day6;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Gamma {
	private static HashMap<String, String> computeGrade(HashMap<String,List<Integer>> map) {
		Set<String> names=map.keySet();
		HashMap<String, String> resMap=new HashMap<String, String>();
		for(String name:names) {
			List<Integer> scores=map.get(name);
			String grade="";
			if(scores.get(0)>85 && scores.get(1)>85) {
				grade="a";
			}else {
				grade="b";
			}
			resMap.put(name, grade);
		}
		return resMap;
//		resMap.forEach((k,v)->System.out.println(k+" -> "+v));	
	}
	public static void main(String[] args) {
		HashMap<String,List<Integer>> map=new HashMap<String, List<Integer>>();
		Scanner sc=new Scanner(System.in);
		System.out.println("ENTER NUMBER OF STUDENTS: ");
		int n=sc.nextInt();
		sc.nextLine();
		for(int i=0;i<n;i++) {
			System.out.println("enter name of student "+i+1);
			String name=sc.nextLine();
			List<Integer> marks = new ArrayList<>();
			System.out.println("ENTER MARKS OF PYTHON AND JAVA (SPACE-SEPERATED)");
			String[] str=sc.nextLine().split(" ");
			marks.add(Integer.parseInt(str[0]));
			marks.add(Integer.parseInt(str[1]));
			
			map.put(name, marks);
		}
		
//		map.put("amaan",Arrays.asList(89,92));
//		map.put("ayaan",Arrays.asList(86,86));
//		map.put("arshad",Arrays.asList(76,82));
		
		computeGrade(map).forEach((k,v)->System.out.println(k+" -> "+v));;
	}
}
