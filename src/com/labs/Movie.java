/*
Create a class named Movie with the fields: movieName, hero, heroine, and budget.
Use constructor chaining as follows:
Create a no-argument constructor.
From the no-argument constructor, call the one-argument constructor using this().
From the one-argument constructor, call the two-argument constructor.
From the two-argument constructor, call the three-argument constructor.
From the three-argument constructor, call the four-argument constructor.
The four-argument constructor should initialize all fields.
Create a method named display() to print all movie details.
In the main() method, create only one object using the no-argument constructor and call the display() method to print the values.*/
package com.labs;

public class Movie {
	String MovieName;
	String Hero;
	String Heroine;
	double Budget;

	Movie() {
		System.out.println("No arg Constructor Called");

	}

	Movie(String MovieName) {
		this();
		System.out.println("One arg Constructor Called");

	}

	Movie(String MovieName, String Hero) {
		this("Dhruva");
		System.out.println("Two arg Constructor Called");

	}

	Movie(String MovieName, String Hero, String Heroine) {
		this("Dhruva", "Charan");
		System.out.println("Three arg Constructor Called");

	}

	Movie(String MovieName, String Hero, String Heroine, double Budget) {
		this("Dhruva", "Charan", "Kajal");
		System.out.println("Four arg Constructor Called");
		this.MovieName = MovieName;
		this.Hero = Hero;
		this.Heroine = Heroine;
		this.Budget = Budget;

	}

	public static void main(String[] args) {
		System.out.println("Main Method Started!");

		Movie m = new Movie("Dhruva", "Charan", "Kajal", 20000.00);
		m.display();
	}

	void display() {
		System.out.println("Movie Name is: " + MovieName);
		System.out.println("Hero Name: " + Hero);
		System.out.println("Heroine Name : " + Heroine);
		System.out.println("Movie Budget is: " + Budget);

	}
}
