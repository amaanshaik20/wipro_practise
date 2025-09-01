package com.wipro.day4;
//Singleton Design Pattern

class Animal{
	public static Animal animal=new Animal();
	private Animal(){
		
	}
	public static Animal getInstance() {
//		if(animal==null) {
//			animal=new Animal();
//		}
//		
		return animal;
	}
	public static void close() {
		if(animal!=null)
			animal=null;
	}
}
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Animal a=Animal.getInstance();
		Animal b=Animal.getInstance();
		System.out.println(a);
		System.out.println(b);
		
//		Runtime r=new Runtime();
		
		Runtime runtime=Runtime.getRuntime();
		Runtime runtime1=Runtime.getRuntime();
		System.out.println(runtime);
		System.out.println(runtime1);
		
		
		long freeMem=runtime.freeMemory()/1024;
		System.out.println("Free Memory"+freeMem+" kb");
		
		Main m=null;
		for(int i=1;i<1000000;i++) {
			m=new Main();
		}
//		m=null;
		long freeMem1=runtime.freeMemory()/1024;
		System.out.println("Free Memory"+freeMem1+" kb");
		
//		System.gc();
		
		long freeMem2=runtime.freeMemory()/1024;
		System.out.println("Free Memory"+freeMem2+" kb");
		
		long memUsed=freeMem-freeMem2;
		System.out.println("MEMORY USED "+memUsed+" kb");

	}

}
