package com.oops.interfaces;

public class Horse implements Animal {

	public static void main(String[] args) {
		Horse h = new Horse();
		h.sound();
		h.walk();
		h.eat();
	}

	@Override
	public void sound() {
		System.out.println("Neigh........");
	}

	@Override
	public void walk() {
		System.out.println("Horse Runs Faster ");
	}

	@Override
	public void eat() {
		System.out.println("Horse Can eat Grass only");
	}

}
