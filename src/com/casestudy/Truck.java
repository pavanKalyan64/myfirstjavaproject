package com.casestudy;

public class Truck extends Vehicle {
	void getTruck() {
		System.out.println("Truck can load cargo");
	}

	public static void main(String[] args) {
		Truck t = new Truck();

		t.name = "TATA Truck";
		t.speed = 110;
		t.start();
		t.getSpeed();
		t.getTruck();
		t.stop();

	}

}
