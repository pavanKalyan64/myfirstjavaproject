package com.Assignment;

import java.util.Scanner;

public class Ass1 {

	public static void main(String[] args) {
		Ass1 a1 = new Ass1();
		Scanner sc = new Scanner(System.in);
		System.out.println("What is your FirstName: ");
		String fn = sc.next();
		System.out.println("What is your LastName: ");
		String ln = sc.next();

		System.out.println("What is Your Age: ");
		int ag = sc.nextInt();

		System.out.println("What is Your Gender: ");
		char ch = sc.next().charAt(0);

		System.out.println("What is your Height: ");
		float hi = sc.nextFloat();

		System.out.println("Are You a Student? (true/false): ");
		boolean boo = sc.nextBoolean();

		System.out.println("Waht is Your Fathername: ");
		String fh = sc.next();

		a1.myname(ln, fn);
		a1.myage(ag);
		a1.mygender(ch);
		a1.myheight(hi);
		a1.role(boo);
		a1.finalname(fh);

	}

	void myname(String Firstname, String Lastname) {
		String Fullname = Firstname + " " + Lastname;
		System.out.println("My Full Name is: " + Fullname);
	}

	void myage(int age) {
		System.out.println("My age is: " + age);

	}

	void mygender(char gender) {
		System.out.println("My Gender is: " + gender);
	}

	void myheight(float Height) {
		System.out.println("My Gender is: " + Height);
	}

	void role(boolean Student) {
		System.out.println("Are You a Student: " + Student);
	}

	void finalname(String Fathername) {
		System.out.println("My Father Name is: " + Fathername);

	}

}
