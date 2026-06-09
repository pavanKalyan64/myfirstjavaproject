package com.practice;

//Q) WAP to find the given number is perfect number or not ..?
//A perfect number is a positive integer that is equal to the 
//sum of its proper divisors, excluding itself.
public class PerfectNumber {

	public static void main(String[] args) {

		for (int num = 1; num <= 100; num++) {
			int sum = 0;
			for (int i = 1; i <= num / 2; i++) {
				if (num % i == 0) {
					sum = sum + i;
				}
			}
			if (sum == num) {
				System.out.println(num);
			}

		}

	}

}
