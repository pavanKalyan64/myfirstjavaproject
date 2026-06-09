/*Write a Java program with the following requirements:
Create a class Student.
The class must contain instance variables (such as id, name,branch, marks)
Create a parameterized constructor to initialize these variables.
In the main() method, create only one object of the class.
Using that single object:
initialize values through the constructor
display all the details.*/

package com.labs;

public class Student1 {
	int sid;
	String sname;
	String sbranch;
	int smarks;

	Student1(int sid, String sname, String sbranch, int smarks) {
		System.out.println("arg Constructor called!");
		this.sid = sid;
		this.sname = sname;
		this.sbranch = sbranch;
		this.smarks = smarks;

	}

	public static void main(String[] args) {
		Student1 s1 = new Student1(34, "Kalyan", "JFS", 90);
		s1.marks();
		Student1 s2 = new Student1(30, "Pavan", "JFS", 99);
		s2.marks();
	}

	void marks() {
		System.out.println("Student ID: " + sid);
		System.out.println("Student Name: " + sname);
		System.out.println("Student Branch: " + sbranch);
		System.out.println("Student Marks: " + smarks);
	}
}
