package com.wipro.day11;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
 
public class Main1 {
 
	public static void main(String[] args) {		
		String item="abc";
		int times=3;
		System.out.println(modifyListConcurrently(item,times));
	}
 
	private static List<String> modifyListConcurrently(String item, int times) {
		 CopyOnWriteArrayList<String> list = new CopyOnWriteArrayList<>();
//	        ArrayList<String> list=new ArrayList<>();
	        Runnable r=()->{
	        	for(int i=0;i<times;i++)
	        		list.add(item);
	        };
	       Thread t1=new Thread(r);
	       Thread t2=new Thread(r);
	       t1.start();
	       t2.start();
	       // Wait for both threads to complete 
	        try {
	            t1.join();
	            t2.join();
	        } catch (InterruptedException e) {
	            e.printStackTrace();
	        }

		return list;
	}
 
}
