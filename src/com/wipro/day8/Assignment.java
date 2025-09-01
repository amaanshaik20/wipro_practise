package com.wipro.day8;

import java.util.LinkedHashMap;
import java.util.Set;

/*1. Write a program that finds the first 
 * non-repeating character in a given string 
 * and returns it. If all characters repeat, return '_'
Like 'abacbc' returns '_' but 'abcda' returns 'b'*/
public class Assignment {
	public static void main(String[] args) {
		String s="amaannb";
		LinkedHashMap<Character, Integer> map=new LinkedHashMap<Character, Integer>();
		for(int i=0;i<s.length();i++) {
			int c=map.getOrDefault(s.charAt(i), 0);
			map.put(s.charAt(i), c+1);
		}
		int flag=0;
		char ans = 0;
		Set<Character> keys=map.keySet();
		for(Character key:keys) {
			int value=map.get(key);
			if(value==1) {
				ans=key;
				flag=1;
				break;
			}
		}
		System.out.println(flag==0?"-":ans);
		
				
	}
}
