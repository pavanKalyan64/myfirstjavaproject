package com.oops.inheritence;

public class Child extends Parent {
	String getname() {
		String name = "Pavan";

		return name;

	}

	public static void main(String[] args) {
		Child c = new Child();

		// 1) child object child reference
		System.out.println("child object child reference");
		// by using child object child reference
		// we can call child class functionalities and parent class functionalities
		Child c1 = new Child();
		System.out.println("Child:" + c1.getname());
		System.out.println("Parent: " + c1.getage());

		System.out.println("child object parent reference");
		// 2) child object parent reference
		// we can call call only parent functionalities but not child class
		// functionalities
		Parent p = new Child();
		// he method getname() is undefined for the type Parent
		// p.getname();
		// p.getage(); allowed

		System.out.println("Parent:" + p.getage());

		System.out.println("Parent Object and Parent Reference");
		// 3) Parent Object and Parent Reference
		// by using Parent Object and Parent reference
		// we can call Parent class Functionalities only but not child class
		// functionalities
		// p1.getname();
		Parent p1 = new Parent();
		// p1.getage(); allowed

		System.out.println("Parent: " + p1.getage());

		System.out.println("Parent Object Child Reference");
		// 4) Parent Object Child Reference
		// Type mismatch: cannot convert from Parent to Child
		// Child c1=new Parent();
		// but when we do type casting
		// here we ClassCastException:
		// Exception in thread "main" java.lang.ClassCastException: class
		// com.oops.inheritence.
		// Parent cannot be cast to class com.oops.inheritence.Child
//		Child c2 = (Child) new Parent();
//		c2.getage();
//		c2.getname();
//		System.out.println("Child: " + c2.getname());
//		System.out.println("Parent: " + c2.getage());

	}

}
