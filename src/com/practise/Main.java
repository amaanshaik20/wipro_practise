package com.practise;

public class Main {

		// TODO Auto-generated method stub
		public static void print(Racer racer) {
			System.out.println(racer.getRacerName()+" races on "+racer.getBike().getModel());
		}
		public static void main(String[] args) {
			Racer racer=new Racer("amaan", new Bike("Ntorq"));
			print(racer);
		}

	

}
