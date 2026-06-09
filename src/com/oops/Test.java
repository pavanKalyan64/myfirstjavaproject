package com.oops;

public class Test {
	Test ref;

	@Override
	protected void finalize() throws Throwable {
		System.out.println("finalised method is called");
	}

	public static void main(String[] args) {
		System.out.println("main");
		Test obj1 = new Test();
		Test obj2 = new Test();
		Test obj3 = new Test();
		obj1.ref = obj2;
		obj2.ref = obj3;
		obj3.ref = obj1;
		
		
		obj1 = null;
		obj2 = null;
		obj3 = null;

		System.gc();
	}
}
