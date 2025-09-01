package com.wipro.day1;

import java.util.Scanner;

public class Main3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int a[]=new int[n];
		int sum1=0;
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
			sum1+=a[i];
		}
//		System.out.println(sum1);
		
		int sum=((n+1)*(n+2))/2;
		
		System.out.println(sum-sum1);
		
	}

}
