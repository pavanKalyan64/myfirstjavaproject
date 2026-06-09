/*Create a class Book with the data members bookName and price, and define a parameterized constructor
 *  to initialize them and display their values.
Create a child class Author that extends Book and contains the data members authorName and authorState.
 Define a parameterized constructor in the Author class with 4 parameters (authorname,authorstate,bookName and price).
  From this constructor, invoke the parameterized constructor of the Book class using super(bookName, price). 
Create a main class Details. In the main() method, create an object of the Author class to invoke the child class constructor, 
from child class constructor invoke the parent class constructor.*/
package com.labs;

class Book {
	String BookName;
	double BookPrice;

	Book(String BookName, double BookPrice) {
		System.out.println("Two arg Constructor Called!");
	}
}

class Author extends Book {
	String AuthorName;
	String AuthorSate;

	Author(String BookName, double BookPrice, String AuthorName, String AuthorSate) {
		super(BookName, BookPrice);
		System.out.println("Four arg Constructor Called!");
		this.BookName = BookName;
		this.BookPrice = BookPrice;
		this.AuthorName = AuthorName;
		this.AuthorSate = AuthorSate;

	}

	void display() {
		System.out.println("Name Of the Book: " + BookName);
		System.out.println("Price of Book: " + BookPrice);
		System.out.println("Name Of the Author : " + AuthorName);
		System.out.println("State Of  Author: " + AuthorSate);
	}

}

public class Details {

	public static void main(String[] args) {
		System.out.println("Main Method Started!");
		Author a = new Author("Nenu", 100.00, "Pavan", "Andhra Pradesh");
		a.display();

	}

}
