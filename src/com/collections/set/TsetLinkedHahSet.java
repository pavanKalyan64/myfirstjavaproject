package com.collections.set;

import java.util.LinkedHashSet;
import java.util.Set;

public class TsetLinkedHahSet {

	public static void main(String[] args) {
		Set<Integer> s = new LinkedHashSet<>();
		s.add(10);
		s.add(20);
		s.add(30);
		s.add(40);
		s.add(50);
		System.out.println(s);
	}

}
