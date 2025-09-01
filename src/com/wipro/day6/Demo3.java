package com.wipro.day6;
class Store<T>{
	private T data;
 
	public T getData() {
		return data;
	}
 
	public void setData(T data) {
		this.data = data;
	}
 
	public Store() {
		super();
		// TODO Auto-generated constructor stub
	}
 
	public Store(T data) {
		super();
		this.data = data;
	}	
	public Object print() {
		if(data instanceof String) {
			return((String) data).toUpperCase();
		}
		return data;
	}
}
public class Demo3 {
	public static void main(String[] args) {
		Store<String> ref=new Store<>();
		ref.setData("java");
		System.out.println(ref.print());

		Store<Boolean> ref1=new Store<>();
		ref1.setData(true);
		System.out.println(ref1.print());
	}
 
}