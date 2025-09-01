package com.wipro.day8;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

//7. Write a program that merges two Map<String, Integer>. 
//If a key exists in both maps, sum their values.
//Like
//map1 = {apple=10,banana=5,mango=8}  
//map2 = {banana=3,mango=7,orange=6}  

//{apple=10,banana=8,mango=15,orange=6}
public class Assignment3 {
	public static void main(String[] args) {
        Map<String, Integer> map1 = new LinkedHashMap<>();
        Map<String, Integer> map2 = new LinkedHashMap<>();
        map1.put("apple", 10);
        map1.put("banana", 5);
        map1.put("mango", 8);

        map2.put("banana", 3);
        map2.put("mango", 7);
        map2.put("orange", 6);
        
        Set<String> set1 = map1.keySet();
        Set<String> set2 = map2.keySet();
        Map<String, Integer> result = new LinkedHashMap<>();
        for (String x : set1) {
            result.put(x, map1.get(x));
        }
        for (String x : set2) {
        	int val=map2.get(x);
            int sum = result.getOrDefault(x, 0) + val;
            result.put(x, sum);
        }
        
        result.forEach((k,v)->System.out.println(k+" "+v));
    }
}
