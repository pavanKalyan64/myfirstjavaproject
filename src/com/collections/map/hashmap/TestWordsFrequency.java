package com.collections.map.hashmap;

import java.util.HashMap;
import java.util.Map;

public class TestWordsFrequency {

	public static void main(String[] args) {
		String s = "Java is Java Java is Called Java";
		String[] s1 = s.split(" ");

		Map<String, Integer> m = new HashMap<>();

		for (int i = 0; i < s1.length; i++) {
			String words = s1[i];
			m.put(words, m.getOrDefault(words, 0) + 1);
		}
		System.out.println(m);

	}

}
