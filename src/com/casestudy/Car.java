package com.casestudy;

public class Car extends Vehicle {
	void getsunroof() {
		System.out.println("Car can open it's Sunroof");
	}

	public static void main(String[] args) {
		Car c = new Car();
		c.name = "BMW";
		c.speed = 200;
		c.start();
		c.getSpeed();
		c.getsunroof();
		c.stop();

	}

}
