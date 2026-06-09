package com.collections;

import java.util.LinkedList;
import java.util.List;

public class TestListAdd {

	public static void main(String[] args) {

		List<String> str = new LinkedList<>();

		str.add("Python");
		str.add("c");
		str.add("c++");
		str.add("Python");
		for (int i = 0; i < str.size(); i++) {
			if (str.get(i) == "Python") {
				str.add(i + 1, "Java");
			}
		}
		System.out.println(str);

	}

}
