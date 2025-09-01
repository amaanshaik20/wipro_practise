package com.wipro.day5;

import java.util.Scanner;

class BankAccount{
	double balance;
	public BankAccount(double balance) {
		this.balance=balance;
	}
	public void deposit(double amount) throws NegativeNumException{
		if(amount<0) {
			throw new NegativeNumException("AMOUNT CANNOT BE NEGATIVE");
		}
		balance+=amount;
		System.out.println("CURRENT BALANCE: "+balance);
	}
	public void withdraw(double amount) throws InsufficientBalanceException,NegativeNumException  {
		if(amount<0) {
			throw new NegativeNumException("AMOUNT CANNOT BE NEGATIVE");
		}
		if(balance>amount) {
			balance-=amount;
			System.out.println("CURRENT BALANCE: "+balance);
		}else {
			throw new InsufficientBalanceException("INSUFFICIENT BALANCE");
		}
	}
}

public class Alpha2 {

	public static void main(String[] args)  {
		// TODO Auto-generated method stub
		BankAccount ba=new BankAccount(3000);
		Scanner sc=new Scanner(System.in);
		System.out.println("YOUR CURRENT BALANCE IS "+ba.balance);
		System.out.println("DO YOU WANT TO [D]EPOSIT OR [W]ITHDRAW");
		String choice=sc.nextLine();
		if(choice.equalsIgnoreCase("d")) {
			System.out.println("ENTER AMOUNT TO DEPOSIT: ");
			int amount=sc.nextInt();
//			if(amount>0) {
//				ba.deposit(amount);
//			}else {
//				throw new NegativeNumException("AMOUNT CANNOT BE NEGATIVE");
//			}
			try {
				ba.deposit(amount);
			} catch (NegativeNumException e) {
				System.out.println(e.getMessage());
			}
		}else if(choice.equalsIgnoreCase("w")) {
			System.out.println("ENTER AMOUNT TO WITHDRAW: ");
			int amount=sc.nextInt();
			
			try {
				ba.withdraw(amount);
			} catch (InsufficientBalanceException e) {
				System.out.println(e.getMessage());
			} catch (NegativeNumException e) {
				// TODO Auto-generated catch block
				System.out.println(e.getMessage());
			}
		}

	}

}
