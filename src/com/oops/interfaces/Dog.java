package com.oops.interfaces;

public class Dog implements Animal {
	String name = "Pavan";

	public static void main(String[] args) {
		Dog d = new Dog();
		d.sound();
		d.walk();
		d.eat();
	}

	@Override
	public void sound() {
		System.out.println("Bow Bow");
	}

	@Override
	public void walk() {
		System.out.println("Dog Walk like Dog");
	}

	@Override
	public void eat() {
		System.out.println("Dog can eat veg and Non veg");
	}

	@Override
	public void sleep() {
		System.out.println("Dog Sleep Morning And Actives At night");
	}

}
