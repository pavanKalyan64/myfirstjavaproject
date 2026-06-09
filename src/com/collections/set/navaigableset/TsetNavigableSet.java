package com.collections.set.navaigableset;

import java.util.NavigableSet;
import java.util.TreeSet;

public class TsetNavigableSet {

	public static void main(String[] args) {
		// System.out.println("hii");

		NavigableSet<Integer> n = new TreeSet<>();

		n.add(200);
		n.add(300);
		n.add(600);
		n.add(500);
		n.add(800);
		n.add(1000);
		n.add(2000);

		// Returns the greatest element in this set less than or equal to the given
		// element,
		// or null if there is no such element.
		System.out.println(n.floor(400));

		// Returns the least element in this set greater than or equal to the given
		// element,
		// or null if there is no such element.
		System.out.println(n.ceiling(900));

		// Returns the greatest element in this set strictly less than the given
		// element,
		// or null if there is no such element.
		System.out.println(n.lower(300));

		// Returns the least element in this set strictly greater than the given
		// element,
		// or null if there is no such element.
		System.out.println(n.higher(800));
	}

}
