package com.practise;

public class Racer {
	private String racerName;
	private Bike bike;

	public Racer() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Racer(String racerName, Bike bike) {
		this.racerName = racerName;
		this.bike = bike;
	}

	public String getRacerName() {
		return racerName;
	}

	public void setRacerName(String racerName) {
		this.racerName = racerName;
	}

	public Bike getBike() {
		return bike;
	}

	public void setBike(Bike bike) {
		this.bike = bike;
	}

}
