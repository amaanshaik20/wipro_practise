package com.wipro.day9;
interface Notification{
	void pushMessage(String message);
}
class EmailNotification implements Notification{

	@Override
	public void pushMessage(String message) {
		System.out.println("Email "+message);
		
	}
	
}
class SMSNotification implements Notification{
	
	@Override
	public void pushMessage(String message) {
		System.out.println("Text ME "+message);
		
	}
}
class CallNotification implements Notification{
	@Override
	public void pushMessage(String message) {
		System.out.println("Call "+message);
	}
}
class NotificationFactory {
	
	public static Notification notifyUser(String mode) {
		Notification notification=null;
		if(mode.equals("sms")) {
			notification=new SMSNotification();
		}else if(mode.equals("email")) {
			notification=new EmailNotification();
		}else if(mode.equals("call")) {
			notification=new CallNotification();
		}
		else {
			System.out.println("INVALID MODE");
			System.exit(0);
		}
		return notification;
	}
	
}
