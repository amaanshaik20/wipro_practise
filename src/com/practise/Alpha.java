package com.practise;

public class Alpha {
	private static Alpha alpha;
	private Alpha() {
		
	}
	public static Alpha getInstance() {
		if(alpha==null) {
			alpha=new Alpha();
			System.out.println("NEW INSTANCE CREATED");
		}
		return alpha;
	}
	
	public static void deleteInstance() {
		if(alpha!=null) {
			alpha=null;
			System.out.println("INSTANCE DELETED");
		}
	}
}

