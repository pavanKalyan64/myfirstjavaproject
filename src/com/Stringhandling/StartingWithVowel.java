package com.Stringhandling;

public class StartingWithVowel {

	public static void main(String[] args) {

		String s = "JAVA IS SIMPLE WHEN YOU PRACTICE";

		// Convert string to upper case (optional safety)
		s = s.toUpperCase();

		// Split the string into words
		String[] words = s.split("\\s");

		System.out.println("Words starting with vowel:");

		for (String word : words) {
			char ch = word.charAt(0);

			if (ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {
				System.out.print(word + " ");
			}
		}
	}
}
