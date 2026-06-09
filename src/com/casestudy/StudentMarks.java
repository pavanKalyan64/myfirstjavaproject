package com.casestudy;

import java.util.Scanner;

public class StudentMarks {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter number of students: ");
		int n = sc.nextInt();

		int[] marks = new int[n];

		// 1. Read marks using while loop
		int i = 0;
		while (i < n) {
			System.out.print("Enter mark of student " + (i + 1) + ": ");
			marks[i] = sc.nextInt();
			i++;
		}

		int highest = marks[0];
		int lowest = marks[0];
		int sum = 0;

		// 2. Using for loop
		System.out.println("\nAll Marks:");
		for (int j = 0; j < n; j++) {
			System.out.print(marks[j] + " ");

			// Find highest
			if (marks[j] > highest) {
				highest = marks[j];
			}

			// Find lowest
			if (marks[j] < lowest) {
				lowest = marks[j];
			}

			sum += marks[j];
		}

		double average = (double) sum / n;

		System.out.println("\n\nHighest Mark: " + highest);
		System.out.println("Lowest Mark: " + lowest);
		System.out.println("Average Marks: " + average);

		sc.close();
	}
}