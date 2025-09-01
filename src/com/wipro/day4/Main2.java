package com.wipro.day4;

import java.util.function.Function;
import java.util.function.Predicate;

@FunctionalInterface
interface Compute{
	int calc(int a, int b);
}
 
public class Main2{
	public static void main(String[] args) {
		//lambda expression
		Compute addRef=(x,y)->{return x+y;};
		Compute prodRef=(q,w)->q*w;
		Compute maxRef=(c,b)->(c>b)?c:b;
		Compute absValue=(c,b)->(c-b<0)?-(c-b):c-b;
		
		System.out.println(addRef.calc(8, 9));
//		System.out.println(prodRef.calc(8, 9));
//		System.out.println(maxRef.calc(8, 9));
//		System.out.println(absValue.calc(9, 8));
		
		//java.util.function.Predicate		
		Predicate<String> p=(s)->s.length()>5;
		System.out.println(p.test("Smitha"));
		//java.util.function.Function		
		Function<String, Integer> fn=(s)->s.length();
		System.out.println(fn.apply("Smitha"));
		String words="Java is a simple and easy, type safe language";
		String [] arr=words.split(" ");
		for(String a:arr) {
			if(p.test(a))
				System.out.println(a);
		}
		Function<String, String> fnUpper=(s)->s.toUpperCase();
		for(String a:arr) {			
				System.out.println(fnUpper.apply(a));
		}
	}	
}