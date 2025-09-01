package com.wipro.day11;

class Printer{
    synchronized public void print(String msg){
        System.out.println("[ ");
        try{
            System.out.println(msg);
            Thread.sleep(3000);
        }catch(Exception ex){}
        System.out.println(" ]");
    }
}
public class SimpleSyncDemo{
	public static void main (String[] args)
	{
		Printer p=new Printer();
		Thread th1=new Thread(()->{
//			synchronized(p){
				p.print("one");
//			}
		});		
		Thread th2=new Thread(()->{
//			synchronized(p){
				p.print("two");
//			}
		});		
		th1.start();
		th2.start();			
	}}