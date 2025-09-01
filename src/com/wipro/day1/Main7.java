package com.wipro.day1;

import java.util.LinkedHashSet;
import java.util.Scanner;

public class Main7 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		LinkedHashSet<Integer> set=new LinkedHashSet<Integer>();
		int n=sc.nextInt();
		int a[]=new int[n];
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
		for(int i=0;i<a.length;i++) {
			set.add(a[i]);
		}
		for(int x:set) {
			System.out.println(x);
		}
		
	}
}
