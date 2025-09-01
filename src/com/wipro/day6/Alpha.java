package com.wipro.day6;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Alpha {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<String, Integer> map = new HashMap<String, Integer>();
		System.out.println(map.put("amaan", 22));
		map.put("neelu", null);
		map.put("mabi", 21);
		map.put("neelu", 26);
		map.put(null, null);
		map.put(null, 27);
		map.put(null, null);
		System.out.println(map.toString());
		System.out.println(map.containsKey("mango"));
		Set<String> keySet = map.keySet();
		for (String key : keySet) {
			System.out.println(key + ":" + map.get(key));
		}
		System.out.println("-----------------");

		// 2 use the keySet()
		// Returns a Set view of the keys contained in this map.
		Set<String> set = map.keySet();
		for (String key : set) {
			System.out.println(key + " : " + map.get(key));
		}
		System.out.println("-----------------");
		// 3 use entrySet()
		Set<Map.Entry<String, Integer>> entrySet = map.entrySet();
		for (Map.Entry<String, Integer> es : entrySet) {
			System.out.println(es.getKey() + " - " + es.getValue());
		}
		
		
		System.out.println("-----------------");
		map.forEach((k,v)->System.out.println(k+" :: "+v));
	}

}
