package com.collections.list.vector;

import java.util.Enumeration;
import java.util.Vector;

public class TsetDemoEnumeration {

	public static void main(String[] args) {

		Vector<Integer> v = new Vector<>();

		v.addElement(10);
		v.addElement(20);
		v.addElement(30);
		v.addElement(40);
		v.addElement(null);
		v.addElement(null);

		Enumeration<Integer> en = v.elements();

		while (en.hasMoreElements()) {
			System.out.println(en.nextElement());
		}

	}

}
