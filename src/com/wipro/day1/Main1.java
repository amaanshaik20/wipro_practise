package com.wipro.day1;

import java.util.Scanner;

public class Main1 {
	static void secondLargest(int a[]) {
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int a[]=new int[n];
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
		int p=Integer.MIN_VALUE;
		int vp=Integer.MIN_VALUE;
		for(int i=0;i<a.length;i++) {
			if(a[i]>p) {
				vp=p;
				p=a[i];
			}else if(a[i]>vp) {
				vp=a[i];
			}
		}
		System.out.println("Second Largest Element is: "+vp);
	}

}
