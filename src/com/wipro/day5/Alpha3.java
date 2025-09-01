package com.wipro.day5;

interface StringModifier {
	int count(String s);
}

public class Alpha3 {
	public static int applyStringModifier(String s, StringModifier sm) {
		return sm.count(s);
	}

	public static void main(String[] args) {
		StringModifier countVowels = s -> {
			int count = 0;
			for (char c : s.toCharArray()) {
				if ("AEIOUaeiou".indexOf(c) != -1) {
					count++;
				}
			}
			return count;
		};

		StringModifier sumDigits = s -> {
			int sum = 0;
			for (char c : s.toCharArray()) {
				if (Character.isDigit(c)) {
//					sum+=(int)(c-48);
					sum += Character.getNumericValue(c);
//					sum+=c;
				}
			}
			return sum;
		};

		String input = "SHAIK123";
		System.out.println("Number of vowels: " + applyStringModifier(input, countVowels));
		System.out.println("Sum of digits: " + applyStringModifier(input, sumDigits));
	}

}
