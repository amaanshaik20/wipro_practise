package com.wipro.practise;

class Amaan{
	private int age;
	private int IQ;
	private Glasses glasses;
	public Amaan() {}
	public Amaan(int age,int IQ,Glasses glasses) {
		this.age=age;
		this.IQ=IQ;
		this.glasses=glasses;
	}
	public int getAge() {
		return age;
	}
	public int getIQ() {
		return IQ;
	}
	public Glasses getGlass() {
		return glasses;
	}
	
}
class Glasses{
	private double power;
	public Glasses() {
		
	}
	public Glasses(Double power) {
		this.power=power;
	}
	public double getPower() {
		return power;
	}
}
public class Delta {
	public static void main(String[] args) {
		Amaan a=new Amaan(22,10,new Glasses(0.5));
	}
}
