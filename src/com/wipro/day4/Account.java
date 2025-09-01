package com.wipro.day4;

public abstract class Account {
	public abstract double withdraw(double amount);
	
	private String accountNo;
	private String holderName;
	
	public Account(String accountNo, String holderName) {
		if(accountNo.isBlank())
			System.out.println("Account no not valid");
		else
			this.accountNo=accountNo;
		
		this.setHolderName(holderName);
	}
	public String getAccountNo() {
		return accountNo;
	}
 
	public String getHolderName() {
		return holderName;
	}
 
	public void setHolderName(String holderName) {
		this.holderName = holderName;
	}
}
