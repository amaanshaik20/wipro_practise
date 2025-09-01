package com.wipro.day4;

interface StringModifier {
	String modify(String s);
}

public class Main3 {
	static void doJob(String s, StringModifier sm) {
		System.out.println(sm.modify(s));
	}

	public static void main(String[] args) {
		StringModifier ref;
		ref = (s) -> {
			return s.toUpperCase();
		};
		doJob("amaan", ref);
		
		ref = (s) -> new StringBuilder(s).reverse().toString();
		doJob("J2EE", ref);
		
		ref = (s) -> s.replaceAll("[aeiouAEIOU]", "*");
		doJob("alphabets", ref);
		
		
		ref=(s)->{
			String[] ar=s.split(" ");
			if(ar.length==1)
				return ar[0].substring(0,3).toUpperCase();
			else {
				StringBuilder sb=new StringBuilder();
				for(int i=0;i<ar.length;i++) {
					sb.append(ar[i].charAt(0));
				}
				return sb.toString().toUpperCase();
			}
			
		};
		
		doJob("India",ref);
		doJob("South Africa",ref);
		doJob("Shaik Mohammed Amaan",ref);
		
		
//		System.out.println(addRef.modify("amaan"));

//		System.out.println(reverseString.modify("J2EE"));

//		System.out.println(replaceVowels.modify("alphabets"));

	}

}
