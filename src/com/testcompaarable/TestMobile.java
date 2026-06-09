package com.testcompaarable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class TestMobile {

	public static void main(String[] args) {
		System.out.println("main");

		Mobile m = new Mobile("v-20", "Vivo", 20000.00, "Black");
		Mobile m1 = new Mobile("R-9", "Realme", 19000.00, "Blus");
		Mobile m2 = new Mobile("neo-10", "IQ100", 40000.00, "White");
		Mobile m3 = new Mobile("One-pr", "One Plus", 10000.00, "Black");

		List<Mobile> l = new ArrayList<>();
		l.add(m);
		l.add(m1);
		l.add(m2);
		l.add(m3);
		Collections.sort(l);
		Iterator<Mobile> itr = l.iterator();

		while (itr.hasNext()) {
			System.out.println(itr.next());
		}

	}

}
