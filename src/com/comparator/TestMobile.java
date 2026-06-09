package com.comparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class TestMobile {

	public static void main(String[] args) {
		
		MobileComparator m1=new MobileComparator("Vivo","V20 Se",20000.00,"Navy-blue");
		MobileComparator m2=new MobileComparator("Realme","Y 31",19000.00,"Navy-blue");
		MobileComparator m3=new MobileComparator("One-Plus","11pro",10000.00,"Navy-blue");
		MobileComparator m4=new MobileComparator("I-Phone","17 Pro Max ",40000.00,"Navy-blue");
		
		List<MobileComparator> l=new ArrayList<>();
		l.add(m1);
		l.add(m2);
		l.add(m3);
		l.add(m4);
		
		Comparator<MobileComparator> s=new Comparator<>()
		{
			@Override
			public int compare(MobileComparator o1, MobileComparator o2) {
				if (o1.getPrice() < o2.getPrice()) {
					return -1;
				} 
				else if (o1.getPrice() > o2.getPrice()) {
					return 1;
				}

				return 0;
			}
		};
		
		Collections.sort(l, s);
		
		for(MobileComparator mo:l) {
			System.out.println(mo);
		}
	}
}