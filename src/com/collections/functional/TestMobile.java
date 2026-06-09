package com.collections.functional;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class TestMobile {

	public static void main(String[] args) {

		Mobile m = new Mobile("V20", "Vivo", 20000.00, "Blue");
		Mobile m1 = new Mobile("I16 Max", "IPhone", 150000.00, "Orange");
		Mobile m2 = new Mobile("R25", "Realme", 18000.00, "Black");
		Mobile m3 = new Mobile("9R", "OnePlus", 50000.00, "Sky Blue");

		List<Mobile> l = new ArrayList<>();
		l.addLast(m);
		l.addLast(m1);
		l.addLast(m2);
		l.addLast(m3);
		Comparator<Mobile> com = new Comparator<Mobile>() 
		
		{

			@Override
			public int compare(Mobile o1, Mobile o2) {
				if (o1.price < o2.price) {
					return -1;
				} else if (o1.price > o2.price) {
					return 1;
				}
				return 0;
			}

		};
		Collections.sort(l,com);
		for (Mobile mo : l) {
			System.out.println(mo);
		}
	}
}