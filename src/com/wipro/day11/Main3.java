package com.wipro.day11;

public class Main3 {	
	static int scount;
	int icount;
	public static void main(String[] args) {
		Main2 m=new Main2();
		Runnable r=()->{
			int i=5; int count=0;
			for(int n=1;n<=i;n++) {
				try {
					count++;scount++; m.icount++;
					Thread.sleep(2000);//1000 ms = 1s
				} catch (InterruptedException e) {
					System.out.println(e.getMessage());
				}
				System.out.println(Thread.currentThread().getName()+" "+n);
			}
			System.out.println("Count: "+count);
		};
		//calling using Java8 Lambda style
		Thread th1=new Thread(r);
		th1.start();
		Thread th2=new Thread(r);
		th2.start();
		try {
		th1.join();
		th2.join();
		}catch(Exception e) {}
		System.out.println(scount);
		System.out.println(m.icount);


	}
}