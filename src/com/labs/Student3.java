/*Create a class named Student with the fields rollNumber, name, and branch.
Define:
A parameterized constructor to initialize rollNumber and name.
Another parameterized constructor that accepts a Student object as a parameter and also takes branch as an additional argument
(i.e., a copy-constructor style constructor).
In the main() method:
Create an object using the first parameterized constructor to initialize the student’s roll number and name, 
and then call the show() method to display the details.
Create another object by passing the reference of the first object along with a branch value to the second constructor, 
and then call the show() method again to display the updated details.*/
package com.labs;

public class Student3 {
	int RollNumber;
	String Name;
	String Branch;

	Student3(int RollNumber, String Name) {
		System.out.println("Parameterized Constructor Called!");
		this.RollNumber = RollNumber;
		this.Name = Name;

	}

	Student3(Student3 b, String Branch) {
		System.out.println("*******Copy Constructor Called!");
		this.RollNumber = b.RollNumber;
		this.Name = b.Name;
		this.Branch = Branch;

	}

	public static void main(String[] args) {

		Student3 s = new Student3(34, "Pavan");
		s.display();
		Student3 s1 = new Student3(s, "JFS");
		s1.display();

	}

	void display() {
		System.out.println("Student RollNumber is: " + RollNumber);
		System.out.println("Student Name is: " + Name);
		System.out.println("Student Branch is: " + Branch);
	}
}
