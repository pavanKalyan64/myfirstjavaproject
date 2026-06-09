package com.collections.functional;

public class Mobile /* implements Comparable<Mobile> */ {
	String brand;
	String name;
	double price;
	String color;

	public String toString() {
		return "Mobile[brand=" + brand + ",name=" + name + ",price=" + price + ",color=" + color + "]";

	}

	public Mobile(String brand, String name, double price, String color) {
		this.brand = brand;
		this.name = name;
		this.price = price;
		this.color = color;

	}
//
//	@Override
//	public int compareTo(Mobile o) {
//		
//		return this.name.compareTo(name);
////		if (this.price < o.price) {
////			return -1;
////		} else if (this.price > o.price) {
////			return 1;
////		}
////		return 0;
//	}

}
