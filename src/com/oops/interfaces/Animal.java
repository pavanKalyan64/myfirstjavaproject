package com.oops.interfaces;

public interface Animal {
	// in this iterface the name variable is bold and italic because in
	// interface there are static final
	String lastname = "Kalyan";

	void sound();

	void walk();

	void eat();

	public default void sleep() {
		System.out.println("Any animal can sleep");
		good();
	}

	public default void pet() {
		good();
	}

	// static method
	// whenever commom behavior
	// we can call static method with interface name only

	public static void breeth() {
		System.out.println("All Animals Breeth");
	}

	// private
	private void good() {
		System.out.println("Good Animal");
		System.out.println("Good Animal");
		System.out.println("Good Animal");
		System.out.println("Good Animal");
		System.out.println("Good Animal");
	}

}
