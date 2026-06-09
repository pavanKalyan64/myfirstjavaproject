package com.labs;

public class PrimeNumbers {
	static boolean isPrime(int n) {
		boolean status = true;
		if (n == 0 || n == 1) {
			return false;
		}

		for (int i = 2; i <= n / 2; i++) {
			if (n % i == 0) {
				status = false;
				break;

			}

		}
		return status;
	}

	public static void main(String[] args) {
		System.out.println("Main method Satrted");
		for (int i = 0; i <= 50; i++) {

			if (isPrime(i)) {
				System.out.print(i+" ");

			}

		}
	}

}
