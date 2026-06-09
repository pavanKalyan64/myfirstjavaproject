package com.exam;

public class April03Q6 {
	public static void main(String[] args) {
		String input = "going2 to3 iam1 school4";
		String[] words = input.split(" ");
		String[] result = new String[words.length];

		for (String word : words) {
			// Extract the number from the word
			int position = 0;
			for (int i = 0; i < word.length(); i++) {
				if (Character.isDigit(word.charAt(i))) {
					position = Character.getNumericValue(word.charAt(i));
					break;
				}
			}
			// Remove the number and place the word in correct position
			String cleanWord = word.replaceAll("[0-9]", "");
			result[position - 1] = cleanWord;
		}

		// Join the words into a sentence
		String output = String.join(" ", result);
		System.out.println(output);
	}
}
