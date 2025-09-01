package com.wipro.day5;

interface NumberProcessor {
	int process(int num);
}

public class NumberProcessorDemo {
	public static int applyNumberProcessing(int num, NumberProcessor processor) {
		return processor.process(num);
	}

	public static void main(String[] args) {
		NumberProcessor square = num -> num * num;
		NumberProcessor evenOrOdd = num -> (num % 2 == 0) ? 1 : 0;
		NumberProcessor factorial = num -> {
			int fact = 1;
			for (int i = 2; i <= num; i++) {
				fact *= i;
			}
			return fact;
		};

		int input = 5;

		System.out.println("Square: " + applyNumberProcessing(input, square));

		int c = (int) applyNumberProcessing(input, evenOrOdd);
		if (c == 1) {
			System.out.println(input + " is EVEN");
		} else {
			System.out.println(input + " is ODD");
		}

		System.out.println("Factorial: " + applyNumberProcessing(input, factorial));
	}

}
