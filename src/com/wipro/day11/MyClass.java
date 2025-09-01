package com.wipro.day11;

public class MyClass implements Runnable {
    private int instanceVar = 0; // Each object has its own copy
 
    public void run() {
        for (int i = 0; i < 5; i++) {
            instanceVar++;
            System.out.println(Thread.currentThread().getName() + " - instanceVar: " + instanceVar);
        }
    }
 
    public static void main(String[] args) {
        MyClass obj1 = new MyClass();
        MyClass obj2 = new MyClass();
 
        Thread t1 = new Thread(obj1);
        Thread t2 = new Thread(obj1);
 
        t1.start();
        t2.start();
    }
}