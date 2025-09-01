package com.wipro.day11;

class MyThread extends Thread {
	public void run() {
		System.out.println(Thread.currentThread().getName());
	}

}

public class Main {

	public static void main(String[] args) {
		MyThread th = new MyThread();
		System.out.println("a " + th.getState());
		th.start();
		System.out.println("b " + th.getState());
		try {
			th.join();
		} catch (InterruptedException e) {
		}
		System.out.println("c " + th.getState());
		System.out.println("Main ends");
	}

}
