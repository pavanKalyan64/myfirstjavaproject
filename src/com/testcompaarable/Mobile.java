package com.testcompaarable;

public class Mobile implements Comparable<Mobile> {
	String name;
	String brand;
	double price;
	String color;

	@Override
	public String toString() {
		return "Mobile [Name=" + name + ", Brand=" + brand + ", Price=" + price + ", Color=" + color + "]";
	}

	public Mobile(String name, String brand, double price, String color) {
		this.name = name;
		this.brand = brand;
		this.price = price;
		this.color = color;

	}

	@Override
	public int compareTo(Mobile o) {
		if (this.price < o.price) {
			
			return -1;
		} else if (this.price > o.price) {
			return 1;

		}

		return 0;
	}

}
