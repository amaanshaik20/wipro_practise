package com.wipro.day9;

import java.util.ArrayList;
import java.util.List;

//Observer pattern
interface Notifier {
    void update(String itemName,String shipmentDate);
}

class EmailNotifier implements Notifier{
	@Override
	public void update(String itemName,String shipmentDate) {
		System.out.print("Email message ---> ");
		System.out.println("Your product "+itemName+" has been shipped on "+shipmentDate);		
	}	
}
class WhatsAppNotifier implements Notifier{
	@Override
	public void update(String itemName,String shipmentDate) {
		System.out.print("WhatsApp message ---> ");
		System.out.println("Your product "+itemName+" has been shipped on "+shipmentDate);		
	}	
}
 class ShipmentSubject {
	private List<Notifier> list = new ArrayList<>();
	// Method to add an observer
    public void addNotifier(Notifier notifier) {
        list.add(notifier);
    }
 
    // Method to remove an observer
    public void removeNotifier(Notifier notifier) {
        list.remove(notifier);
    }
    public void updateShipment(String itemName,String shipmentDate) {
       notifyList(itemName,shipmentDate);
    }
 
    private void notifyList(String itemName,String shipmentDate) {
        for (Notifier n : list) {
            n.update(itemName,shipmentDate);
        }
    }
 
}