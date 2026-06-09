package com.comparator;

public class MobileComparator {

	private String brand;
	private String name;
	private double price;
	private String color;

	public MobileComparator() {

	}

	public MobileComparator(String brand, String name, double price, String color) {
		this.brand = brand;
		this.name = name;
		this.price = price;
		this.color = color;
	}



	@Override
	public String toString() {
		return "Mobile[Brand=" + brand + ", Name=" + name +
				", Price=" + price + ", Color=" + color + "]";
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}
	
}