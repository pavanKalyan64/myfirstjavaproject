package com.oops.interfaces;

public class AnimalPark {
	
	

	public static void main(String[] args) {

		System.out.println("Main Method Started from!");
		System.out.println("Main Method Ended From Animal Park");
		// Cannot instantiate the type Animal
		// Because Of we cannot Create Object For Interface
		// Animal a= new Animal();

		// we can store child to parent reference
		Animal.breeth();
		Animal d = new Dog();
		System.out.println("********Dog Info**********");
		System.out.println(Animal.lastname);
		d.sound();
		d.walk();
		d.eat();
		d.sleep();
		
		

		Animal c = new Cat();
		System.out.println("*******Cat info********");
		c.sound();
		c.walk();
		c.eat();
		c.sleep();


	}

}
