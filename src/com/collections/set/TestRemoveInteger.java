package com.collections.set;

import java.util.HashSet;
import java.util.Set;

public class TestRemoveInteger {

	public static void main(String[] args) {

		Set<Integer> s = new HashSet<>();

		s.add(10);
		s.add(20);
		s.add(30);
		s.add(40);
		s.add(50);

		s.remove(10);
		System.out.println(s);

		Set<Integer> set1 = new HashSet<>();
		Set<Integer> set2 = new HashSet<>();

		set1.add(10);
		set1.add(20);
		set1.add(30);
		set1.add(40);
		set1.add(50);

		set2.add(30);
		set2.add(40);
		set2.add(60);
		set2.add(70);

		System.out.println("Set1: " + set1);
		System.out.println("Set2: " + set2);

		// Create a copy of Set1
		Set<Integer> difference = new HashSet<>(set1);

		// Remove all elements of Set2 from Set1
		difference.removeAll(set2);

		System.out.println("Elements in Set1 but not in Set2: " + difference);
	}

}
