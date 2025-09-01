package com.wipro.day4;

public class Demat extends Account {
	 
	public Demat(String accountNo, String holderName) {
		super(accountNo, holderName);
		// TODO Auto-generated constructor stub
	}
 
	@Override
	public double withdraw(double amount) {		
		return 0.5*amount;
	}
 
}