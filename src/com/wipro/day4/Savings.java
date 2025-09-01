package com.wipro.day4;
public class Savings extends Account{
	public void changePin() {
		System.out.println("Pin changing process started");
	}
 
	public Savings(String accountNo, String holderName) {
		super(accountNo, holderName);
		// TODO Auto-generated constructor stub
	}
 
	@Override
	public double withdraw(double amount) {
		if(amount<=50000)
			return amount;
		else {
			return 0;
		}
	}

}