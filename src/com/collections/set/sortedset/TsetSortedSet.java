package com.collections.set.sortedset;

import java.util.SortedSet;
import java.util.TreeSet;

public class TsetSortedSet {

	public static void main(String[] args) {
		SortedSet<Integer> s = new TreeSet<>();

		s.add(2);
		s.add(7);
		s.add(50);
		s.add(3);
		s.add(1);
		s.add(8);
		s.add(10);
		s.add(20);
		s.add(40);
		System.out.println(s);
		System.out.println(s.reversed());

		System.out.println(s.first());
		System.out.println(s.last());
		System.out.println(s.headSet(7));
		System.out.println(s.tailSet(8));

	}

}
