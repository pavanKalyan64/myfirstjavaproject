package com.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class TestIteratorDemo {

	public static void main(String[] args) {
		Collection<String> str = new ArrayList<>();

		str.add("Pavan");
		str.add("Kalyan");
		str.add("Bharath");
		str.add("Vishnu");
		str.add("Pk");

		Iterator<String> s = str.iterator();
		while (s.hasNext()) {
			String value = s.next();
			System.out.println(value);
		}

	}

}
