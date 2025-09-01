package com.wipro.day6;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Theta {
	public static void main(String[] args) {
		List<Integer> list=new ArrayList<>();
		Scanner sc=new Scanner(System.in);
		for(int i=0;i<6;i++) {
			System.out.println("ENTER NUMBER "+ (i+1));
			list.add(sc.nextInt());
		}
		System.out.println("List is "+list);
		//sort the list of integers
		Collections.sort(list);//ascending order
		Collections.sort(list,Collections.reverseOrder());//descending order
		System.out.println(Collections.frequency(list, sc.nextInt()));
		System.out.println(list);
	}
}
