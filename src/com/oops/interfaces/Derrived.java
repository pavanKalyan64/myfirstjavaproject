package com.oops.interfaces;

class Car implements Vehicle {

	public void start() {
		System.out.println("Car Start with Key");
	}
}

class Bike implements Vehicle {
	public void start() {
		System.out.println("Bike Start With Kick");

	}
}

public class Derrived {

	public static void main(String[] args) {
		Vehicle c = new Car();
		Vehicle b = new Bike();

		c.start();
		b.start();
	}

}
