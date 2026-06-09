package com.oops;

class Shallow implements Cloneable {
	String name;
	int age;
	Location addr;

	@Override
	protected Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		return super.clone();
	}

	public Shallow(String name, int age, Location addr) {
		this.name = name;
		this.age = age;
		this.addr = addr;

	}

}

class Location {
	String city;

	public Location(String city) {
		this.city = city;

	}
}

public class ShallowCopy {

	public static void main(String[] args) throws CloneNotSupportedException {
		Location a = new Location("Andhra");
		Shallow s = new Shallow("Pavan", 18, a);
		System.out.println("***********Before Shallow Copy**********");

		System.out.println(s.name);
		System.out.println(s.age);
		System.out.println(s.addr.city);

		System.out.println("----------------------");
		Shallow s2 = (Shallow) s.clone();

		System.out.println(s2.name);
		System.out.println(s2.age);
		System.out.println(s2.addr.city);

		System.out.println("******After Shaloow******");
		s2.name = "Kalyan";
		s2.age = 22;
		s2.addr.city = "Hyderabad";
		
		System.out.println(s.name);
		System.out.println(s.age);
		System.out.println(s.addr.city);
		System.out.println("----------------------");
		System.out.println(s2.name);
		System.out.println(s2.age);
		System.out.println(s2.addr.city);

//	s2.name="Kalyan";
//	s2.age=22;
//	s2.addr.city="Hyderabad";

	}

}
