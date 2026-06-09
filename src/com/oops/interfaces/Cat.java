package com.oops.interfaces;

public class Cat implements Animal {

	public static void main(String[] args) {
		Cat c = new Cat();
		c.sound();
		c.walk();
		c.sound();
	}

	@Override
	public void sound() {
		System.out.println("Meow Meow");
	}

	@Override
	public void walk() {
		System.out.println("Cat can walk like Cat walk");
	}

	@Override
	public void eat() {
		System.out.println("Cat drinks Milk");
	}

}
