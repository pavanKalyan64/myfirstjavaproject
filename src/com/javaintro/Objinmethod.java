package com.javaintro;

public class Objinmethod {
	void display() { // display is the method

		System.out.println("Welcome Started");
		Objinmethod n = new Objinmethod();
		System.out.println("Welcome Ended");
	}

	@Override
	protected void finalize() throws Throwable {

		System.out.println("Finalize Called !");
	}

	public static void main(String[] args) {
		Objinmethod n1 = new Objinmethod();
		Objinmethod n2 = new Objinmethod();
		Objinmethod n3 = new Objinmethod();
		Objinmethod n4 = new Objinmethod();
//	   Object creation in method

		n1.display(); // calling the method (method name is display)
		System.gc();

		System.out.println(n1);
		System.out.println(n2);
		System.out.println(n3);
		System.out.println(n4);

	}

}
