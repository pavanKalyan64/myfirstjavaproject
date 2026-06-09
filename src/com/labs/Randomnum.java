package com.labs;

import java.util.Random;
import java.util.Scanner;

public class Randomnum {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		Random r = new Random();

		int num = r.nextInt(5, 10);

		int count = 3;

		for (int i = 1; i <= 3; i++) {

			System.out.println("You have " + count + " Chances");
			count--;

			System.out.println("Enetr Number");
			int guess = sc.nextInt();
			if (guess == num) {

				System.out.println("Congratulations");

				break;
			} else if (guess > num) {
				System.out.println("Your Guessing Number is Greater than Random Number , Try less number");

			} else if (guess < num) {
				System.out.println("Your Guessing Number is Less than Random Number ,Try Greater Number");

			}
			if (count == 0) {
				System.out.println("Betterluck next time");
			}

		}
		System.out.println("Random Number");
		System.out.println(num);

	}

}
