package com.Stringhandling;

public class ExamDemo {

	public static void main(String[] args) {
		String name = "going2 to3 iam1 school4";

		String[] words = name.split(" ");

		String[] result = new String[words.length];

		for (String w : words) {

			int ch = w.charAt(w.length() - 1);
			int pos = ch - '0';
			result[pos - 1] = w.substring(0, w.length() - 1);
		}

		for (String r : result) {
			System.out.print(r + " ");
		}
	}

}
