package com.oops;

public class Product {

	int pid;
	String pname;

	@Override
	public String toString() {
		return "Product Details:Product Id: " + pid + " " + "Product Name: " + pname;
	}

	// (1) void Finalize method
	@Override
	protected void finalize() throws Throwable {
		System.out.println("Finalize Method Called!");
	}

	public static void main(String[] args) {
		System.out.println("Main Method Started!");

		Product p1 = new Product();

		System.out.println(p1);// com.oops.Product@27716f4

		Product p2 = new Product();

		System.out.println(p2);// com.oops.Product@8efb846

		p2 = p1;
		System.gc();
		// (2) boolean equals (Object o)
		System.out.println(p1.equals(p2));

		// (3) class getClass()
		// O/P class com.oops.Product
		System.out.println(p1.getClass());// Full Qualified Name of the Class with Class

		// (4) int hashCode

		System.out.println(p1.hashCode());// 41359092=@27716f4

		// convert to hexcode

		int i = 0x27716f4;
		System.out.println(i);

		Product p3 = new Product();
		System.out.println(p3);
		System.out.println(p3.toString());

	}

}
