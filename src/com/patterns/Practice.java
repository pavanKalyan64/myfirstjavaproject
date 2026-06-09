package com.patterns;

class Practice1 implements Cloneable {
	String name;
	int age;
	Address addr;

	@Override
	protected Object clone() throws CloneNotSupportedException {
		return super.clone();
	}

	public Practice1(String name, int age, Address addr) {
		this.name = name;
		this.age = age;
		this.addr = addr;
	}
}

class Address {
	String city;

	public Address(String city) {
		this.city = city;
	}
}

public class Practice {

	public static void main(String[] args) throws CloneNotSupportedException {
		// shallow copy
		Address a = new Address("Andhra");

		Practice1 p1 = new Practice1("Pavan", 18, a);

		System.out.println(p1.name);
		System.out.println(p1.age);
		System.out.println(p1.addr.city);

		System.out.println("------------------------");
		Practice1 p2 = (Practice1) p1.clone();

		System.out.println("After Shallow Copy");
		p2.name = "Kalyan";
		p2.age = 22;
		p2.addr.city = "Hyderabad";
		
		System.out.println(p1.name);
		System.out.println(p1.age);
		System.out.println(p1.addr.city);

		System.out.println(p2.name);
		System.out.println(p2.age);
		System.out.println(p2.addr.city);

	}

}
