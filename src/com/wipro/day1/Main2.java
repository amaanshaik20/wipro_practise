package com.wipro.day1;

import java.util.Scanner;

public class Main2 {
	static void removeDuplicates(int arr[]) {
        int n = arr.length;
        int c = 1;
        for (int i = 0; i < n - 1; i++) {
            if (arr[i] == arr[i + 1]) {
                c++;
            } else {
            	if(c==1) {
            		
            		System.out.println(arr[i] + " ");
            	}
                c = 1;
            }
        }
        if(c==1) {
        	
        	System.out.print(arr[n - 1] + " ");
        }
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int a[]=new int[n];
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
		removeDuplicates(a);
		
		

	}

}
