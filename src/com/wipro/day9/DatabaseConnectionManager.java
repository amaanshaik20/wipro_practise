package com.wipro.day9;

public class DatabaseConnectionManager {
//	singleton design pattern
	private static DatabaseConnectionManager manager;
	private	 DatabaseConnectionManager() {
		// TODO Auto-generated constructor stub
	}
	private static boolean isConnected=false;
	public static DatabaseConnectionManager getInstance() {
		if(manager==null) {
			manager=new DatabaseConnectionManager();
			isConnected=true;
		}
		return manager;
		
	}
//	public String connect() {
//		if(isConnected) {
//			return "already connected";
//		}else {
//			return "connecting";
//		}
//	}
}
