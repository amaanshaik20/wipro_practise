package com.wipro.day4;

import java.util.Scanner;

//Develop an online shopping system that allows users 
//to pay using different methods like card or cash on delivery. 
//Each method has a different transaction fee applied 
//while making a payment.
//
//class Payment
//	double percentage
//	abstract double calculateTotalAmount(double baseAmount);
// 
//class Card inherits Payment and sets the transaction 
//fee percentage to 1%.
//class Cash inherits Payment and sets the transaction 
//fee percentage to 2%.
// 
//class OnlinePaymentSystem that will set up the payment system and 
//return the final amount to be paid after adding the transaction fee.
abstract class Payment{
	 double percentage;
	abstract double calculateTotal(double baseAmount);
	public Payment(double percentage) {
		// TODO Auto-generated constructor stub
		this.percentage=percentage;
		
	}
}
class Card extends Payment{
	
	public Card() {
		super(1);
		// TODO Auto-generated constructor stub
	}

	@Override
	double calculateTotal(double baseAmount) {

		double totalAmount=baseAmount+baseAmount*(percentage/100);
		return totalAmount;
	}
}
class Cash extends Payment{
	
	public Cash() {
		super(2);
		// TODO Auto-generated constructor stub
	}
	@Override
	double calculateTotal(double baseAmount) {
		double totalAmount=baseAmount+baseAmount*(percentage/100);
		return totalAmount;
	}
}

public class OnlinePaymentSystem {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Do You Want To Pay Via Card / Cash: ");
		String mode=sc.nextLine();
		Payment payment=null;
		Card card=new Card();
		Cash cash=new Cash();
		if(mode.equalsIgnoreCase("card")) {
			payment=card;
		}else if(mode.equalsIgnoreCase("cash")) {
			payment=cash;
			
		}else {
			System.out.println("INVALID PAYMENT MODE!");
			System.exit(0);
		}
		System.out.println("ENTER Base Amount:");
		double baseAmount=sc.nextDouble();
		double total = payment.calculateTotal(baseAmount);
		System.out.println(total);
		
		
	}
}
