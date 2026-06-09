package com.Stringhandling;

public class FrequencyNumber {

	public static void main(String[] args) {
		String name = "programming";

		// To keep track of visited characters
		boolean[] visited = new boolean[name.length()];

		for (int i = 0; i < name.length(); i++) {
			if (visited[i]) {
				continue; // Skip already counted characters
			}

			int count = 1;
			for (int j = i + 1; j < name.length(); j++) {
				if (name.charAt(i) == name.charAt(j)) {
					count++;
					visited[j] = true; // Mark as counted
				}
			}

			System.out.println(name.charAt(i) + " - " + count);
		}
	}
}
