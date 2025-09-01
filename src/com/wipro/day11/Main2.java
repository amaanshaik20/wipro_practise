package com.wipro.day11;
class SomeThread implements Runnable{
	public void run() {
		System.out.println(Thread.currentThread().getName());
	}
}
public class Main2 {	
	public static void main(String[] args) {
		SomeThread st=new SomeThread();
		//st.start(); //fails to compile
		Thread th=new Thread(st);
		th.start();
		//calling using Java8 Lambda style
		Thread th1=new Thread(()->{
			System.out.println(Thread.currentThread().getName());
		});
		th1.start();		
	}

	public int icount;
}