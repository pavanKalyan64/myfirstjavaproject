package com.casestudy;

public class Bike extends Vehicle {
	void getbike() {
		System.out.println("Bike can do wheelie");
	}

	public static void main(String[] args) {
		Bike b = new Bike();
		b.name = "Royal Enfield";
		b.speed = 120;
		b.start();
		b.getSpeed();
		b.getbike();
		b.stop();

	}

}
