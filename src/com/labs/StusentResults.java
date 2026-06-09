package com.labs;

import java.util.Scanner;

public class StusentResults {
	int english;
	int telugu;
	int hindi;
	int maths;
	int science;
	int social;

	public static void main(String[] args) {
		StusentResults s = new StusentResults();
		StusentResults s1 = new StusentResults();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter English Marks");
		int english = sc.nextInt();
		System.out.println("Enter Telugu Marks");
		int telugu = sc.nextInt();
		System.out.println("Enter Hindi Marks");
		int hindi = sc.nextInt();
		System.out.println("Enter Maths Marks");
		int maths = sc.nextInt();
		System.out.println("Enter Science Marks");
		int science = sc.nextInt();
		System.out.println("Enter Social Marks");
		int social = sc.nextInt();
		s.Marks(english, telugu, hindi, maths, science, social);
		s1.showdeatails();
	}

	void Marks(int english, int telugu, int hindi, int maths, int science, int social) {

		System.out.println("Total Marks");
		int total = english + telugu + hindi + maths + science + social;
		System.out.println(total);

		averagemarks(total);

	}

	void averagemarks(int total) {
		System.out.println("Average Marks");
		double avg = total / 6;
		System.out.println(avg);
	}

	void showdeatails() {

		System.out.println("English" + english);
		System.out.println("Telugu" + telugu);
		System.out.println("Hindi" + hindi);
		System.out.println("Maths" + maths);
		System.out.println("Science" + science);
		System.out.println("Social" + social);

	}
}
