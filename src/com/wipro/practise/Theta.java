package com.wipro.practise;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Theta {
	public static Map<Character, Integer> genMapOne(String s) {
		Map<Character, Integer> map = new LinkedHashMap<Character, Integer>();
		for (int i = 0; i < s.length(); i++) {
			int c = map.getOrDefault(s.charAt(i), 0);
			map.put(s.charAt(i), c + 1);
		}
		return map;
	}

	public static int[] tripletSum(int arr[]) {
		int res[] = new int[arr.length - 2];
		int k = 0;
		for (int i = 2; i < arr.length; i++) {
			res[k++] = arr[i] + arr[i - 1] + arr[i - 2];
		}
		return res;
	}

	public static int distance(char ch1, char ch2) {
		String s = "qwertyuiopasdfghjklzxcvbnm";
		int n1 = -1, n2 = -1;

		for (int i = 0; i < s.length(); i++) {
			if (ch1 == s.charAt(i)) {
				n1 = i + 1;
			}
			if (ch2 == s.charAt(i)) {
				n2 = i + 1;
			}
		}
		return Math.abs(n1 - n2);
	}

	public static int calculateCost(String word) {
		int cost = 0;
		int dist = 0;
		for (int i = 0; i < word.length() - 1; i++) {
			dist = distance(word.charAt(i), word.charAt(i + 1));
			cost += dist;
		}
		return cost;
	}
	public static String formNewWord(String s,int n) {
		String t="";
		if(n>s.length()) {
			System.out.println("INVALID");
		}else {
			for(int i=0;i<n;i++) {
				t+=s.charAt(i);
			}
			for(int i=s.length()-3;i<s.length();i++) {
				t+=s.charAt(i);
			}
		}
		return t;
	}
	public static String caeserCipher(String s, int n) {
		String t="";
		
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch>='a' && ch<='z') {
				t+=(char)(((ch+n-97)%26)+97);
			}else if(ch>='A'&&ch<='Z') {
				t+=(char)(((ch+n-65)%26)+65);
			}else {
				t+=ch;
			}
		}
		return t;
	}
	
	static float calculateCost(String s,int days) {
		String arr[]=s.split(",");
		float cost=0;
		if(arr[0].equalsIgnoreCase("single")) {
			if(arr[1].equalsIgnoreCase("ac")) {
				cost+=1500;
			}else {
				cost+=1000;
			}
		}else {
			if(arr[1].equalsIgnoreCase("ac")) {
				cost+=2500;
			}else {
				cost+=2000;
			}
		}
		if(arr[2].equalsIgnoreCase("yes")) {
			cost+=250;
		}
		cost=cost*days;
		float gst=(18/100.0f)*cost;
		return cost+gst;
	}
	
	public static Map<String,Integer> genMapThree(List<String> list){
		Map<String,Integer> map=new TreeMap<String, Integer>();
		for(String s:list) {
			String arr[]=s.split("\\|");
			int c=map.getOrDefault(arr[1], 0);
			map.put(arr[1], c+1);
		}
		return map;
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
//		String s=sc.nextLine().toLowerCase();
//		Map<Character,Integer> map=genMapOne(s);
//		map.forEach((k,v)->System.out.println(k+" : "+v));

//		int a[]= {12,8,26,13,9,12,17};
//		int[] tripletSum = tripletSum(a);
//		for(int i=0;i<tripletSum.length;i++) {
//			System.out.println(tripletSum[i]+" ");
//		}	

//		System.out.println(calculateCost("abc"));
	
//		System.out.println(formNewWord("collect coins",3));
		
		System.out.println(caeserCipher("abczABCZ", 3));
		
		
//		String s=sc.nextLine();
//		int n=sc.nextInt();
//		System.out.printf("%.2f",calculateCost(s, n));
		
//		int n=Integer.valueOf(sc.nextLine());
//		List<String> list=new ArrayList<>();
//		for(int i=0;i<n;i++) {
//			String s=sc.nextLine();
//			list.add(s);
//		}
//		Map<String,Integer> map=genMapThree(list);
//		map.forEach((k,v)->System.out.println(k+" : "+v));
	}
}
