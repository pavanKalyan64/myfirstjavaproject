package com.labs;

import java.util.Scanner;

public class Week {

	public static void main(String[] args) {
		System.out.println("1 ->Sunday");
		System.out.println("2 ->Monday");
		System.out.println("3 ->Tuesday");
		System.out.println("4 ->Wednesday");
		System.out.println("5 ->Thusday");
		System.out.println("6 ->Friday");
		System.out.println("7 ->Saturday");

		System.out.println("--------------------------");
		System.out.println("Enter Day");

		Scanner sc = new Scanner(System.in);
		int day = sc.nextInt();

		switch (day) {

		case 1 -> System.out.println("Sunday Id holiday");
		case 2 -> System.out.println("Monaday is Restart Day");
		case 3 -> System.out.println("Tuesday is working day");
		case 4 -> System.out.println("Wednesday is outing with friends");
		case 5 -> System.out.println("Thusday is Working day");
		case 6 -> System.out.println("Friday is Project day");
		case 7 -> System.out.println("Saturday is Project Closing day");
		default -> System.out.println("Invalid Day");
		}

	}

}
