package com.wipro.day8;
class UndefinedIndicesException extends RuntimeException{
	public UndefinedIndicesException(String message) {
		super(message);
		// TODO Auto-generated constructor stub
	}
}
public class Assignment2 {
//	4. Write a program that extracts from index start 
//	to end of a list. If the indices are out of range,
//	handle the exception. start and end are user defined.
	
	public static String extract(String s,int start,int end){
		if((start<end) && end<s.length() && start>=0){
			
			return s.substring(start,end+1);
		}else {
			throw new UndefinedIndicesException("WRONG INDICES");
		}
	}

//5. Write a program that takes two indices, i and j, 
//	then swaps the elements at those positions from the list. 
//	If the indices are out of range, handle the exception.
	
	public static void swap(int a[],int i,int j) {
		if(i<a.length && j<a.length) {
			int temp=a[i];
			a[i]=a[j];
			a[j]=temp;
		}else {
			throw new UndefinedIndicesException("Wrong Indices");
		}
		
	}
	public static void main(String[] args) {
		int start=1;
		int end=7;
		String s="Alphabet";
		String s1=extract(s,start,end);
		System.out.println(s1);
		
		
		int a[]= {1,2,3,4,5};
		swap(a,1,4);
		for(int i=0;i<a.length;i++) {
			System.out.println(a[i]+" ");
		}
		
		
		
	}
}
