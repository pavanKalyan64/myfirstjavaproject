/*Define a superclass named Vehicle with the following:
data members:
registrationNumber
ownerName
A parameterized constructor to initialize both fields.
A copy constructor that copies data from another Vehicle object.
Define a subclass named Car that extends Vehicle with:
data members:
model
price
A parameterized constructor that initializes all fields using the super keyword.
A copy constructor that:
Calls the superclass copy constructor using super
Copies its own data members.
Implement a display() method in the Car class to print all the details of the car.
In the main() method:
Create an object of Car using the parameterized constructor.
Create another Car object using the copy constructor.Display the details of both original and copied object details.*/
package com.labs;

public class Vehicle {

	String registrationNumber;
	String ownerName;

	// Parameterized constructor
	Vehicle(String registrationNumber, String ownerName) {
		System.out.println("Vehicle Parameterized Constructor");
		this.registrationNumber = registrationNumber;
		this.ownerName = ownerName;
	}

	// Copy constructor
	Vehicle(Vehicle v) {
		System.out.println("Vehicle Copy Constructor");
		this.registrationNumber = v.registrationNumber;
		this.ownerName = v.ownerName;
	}

	// MAIN METHOD MUST BE HERE
	public static void main(String[] args) {
		System.out.println("Main Method Started...");
		Car c = new Car("TG07AL6965", "PavanKalyan", "HF-Delux", 870000.00);
		c.display();

		Car c1 = new Car(c);
		c1.display();
	}
}

// Subclass (OUTSIDE Vehicle)
class Car extends Vehicle {

	String model;
	double price;

	Car(String registrationNumber, String ownerName, String model, double price) {
		super(registrationNumber, ownerName);
		System.out.println("Car Parameterized Constructor");
		this.model = model;
		this.price = price;
	}

	Car(Car c) {
		super(c);
		System.out.println("Car Copy Constructor");
		this.model = c.model;
		this.price = c.price;
	}

	void display() {
		System.out.println("Car Registration Number: " + registrationNumber);
		System.out.println("Owner Name: " + ownerName);
		System.out.println("Model: " + model);
		System.out.println("Price: " + price);
		System.out.println("-------------------------");
	}
}
