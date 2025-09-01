package com.wipro.practise;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class DataManager {
	private static DataManager instance;
	private final List<String> itemList;

	private DataManager() {
		itemList = new ArrayList<String>();
	}

	public static synchronized DataManager getInstance() {
		if (instance == null) {
			instance = new DataManager();
		} 
//		else {
//			throw new IllegalStateException("Singleton instance already created. Use getInstance() method");
//		}
		return instance;
	}

	public synchronized void addItem(String item) {
		itemList.add(item);
	}

	public synchronized void removeItem(String item) {
		itemList.remove(item);
	}

	public synchronized List<String> getList() {
		return new ArrayList<>(itemList);
	}
}

public class Gamma {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		DataManager dataManager = null;
		try {
			dataManager = DataManager.getInstance();
		} catch (IllegalStateException e) {
			System.out.println("Caught IllegalStateException: " + e.getMessage());
			scanner.close();
			return;
		}
		dataManager=DataManager.getInstance();
		String input;
		while (!(input = scanner.nextLine()).equalsIgnoreCase("done")) {
			dataManager.addItem(input);
		}

		String itemToRemove = scanner.nextLine();
		dataManager.removeItem(itemToRemove);

		List<String> updatedList = dataManager.getList();
		for (String item : updatedList) {
			System.out.println(item);
		}

		scanner.close();
	}
}
