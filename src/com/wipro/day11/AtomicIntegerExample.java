package com.wipro.day11;

import java.util.concurrent.atomic.AtomicInteger;

class Counter {    
	AtomicInteger count = new AtomicInteger(0);  // Atomic variable
//	int count;
 
    void increment() {
        count.incrementAndGet(); // Atomically increments by 1
//    	++count;
    }
    int getCount(){
    	return count.get();
//    	return count;
    }
}
public class AtomicIntegerExample {
    public static void main(String[] args) throws InterruptedException {
    	Counter counter = new Counter();
 
        // Creating two threads that increment the counter
        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                counter.increment();
            }
        });
 
        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                counter.increment();
            }
        });
 
        t1.start();
        t2.start();
        t1.join(); 
        t2.join();
 
       System.out.println("Final Count: " + counter.getCount());
    }
}