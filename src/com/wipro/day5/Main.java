package com.wipro.day5;

import java.util.Arrays;
import java.util.Scanner;
public class Main {

	public static void compute(String vals) {
		int sum=0;
		String[] arr=vals.split(" ");
		//convert String to integer
		int [] int_arr=new int[arr.length];
		
		for(int i=0;i<arr.length;i++) {
			try {
				int_arr[i]=Integer.parseInt(arr[i]);
				if(int_arr[i]<0) {
					throw new NegativeNumException("Number is negative");
				}
				sum+=int_arr[i];
			}catch (NegativeNumException e) {
				System.out.println(e);
			}
			catch(Exception e) {
				e.printStackTrace();
//				System.out.println(e.getMessage());
				System.out.println("invalid input");
//				System.exit(0);
			}
		}
		
		System.out.println(Arrays.toString(int_arr));
		System.out.println("Sum: "+sum);
	}
	public static void main(String[] args) {		
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter nums");//4 5 4 7 3
		String nums=scan.nextLine();
		compute(nums);
		scan.close();	
	}

}
