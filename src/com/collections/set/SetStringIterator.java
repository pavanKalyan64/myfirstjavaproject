package com.collections.set;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class SetStringIterator {

	public static void main(String[] args) {

		Set<String> str = new HashSet<>();

		str.add("Pavan");
		str.add("Kalyan");
		str.add("Bhrath");
		str.add("Vishnu");

		Iterator<String> itr = str.iterator();

		while (itr.hasNext()) {
			System.out.println(itr.next());// its checking ascee codes

		}

		int[] arr = { 10, 20, 30, 10 };

		Set<Integer> str2 = new HashSet<>();
		for (int ar : arr) {
			if (str2.contains(ar)) {
				System.out.println(ar);
				break;
			} else {
				str2.add(ar);
			}
		}

	}

}
