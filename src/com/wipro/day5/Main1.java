package com.wipro.day5;

import java.util.Arrays;
import java.util.Scanner;

public class Main1 {
 
	public static void compute(String vals) throws NegativeNumException{
		int sum=0;
		String[] arr=vals.split(" ");
		//convert String to integer
		int [] int_arr=new int[arr.length];
		for(int i=0;i<arr.length;i++) {
				int_arr[i]=Integer.parseInt(arr[i]);
				//throw means raise an exception
				if(int_arr[i]<0)
					throw new NegativeNumException("Entered number is negative");
				sum+=int_arr[i];			
		}
		System.out.println(Arrays.toString(int_arr));
		System.out.println("Sum: "+sum);
	}
	public static void main(String[] args) {		
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter nums");//4 5 4 7 3
		String nums=scan.nextLine();
		try {
			compute(nums);
		}catch(NumberFormatException e) {
//			e.printStackTrace();
			System.out.println(e.getMessage());
		}catch(NegativeNumException e) {
			System.out.println(e.getMessage());
		}		
		scan.close();	
	}
 
 
}