package com.collections.list.copyonwritearraylist;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class TestCopyOnWriteArrayList {

	public static void main(String[] args) {

		List<Integer> l = new CopyOnWriteArrayList<>();

		l.add(10);
		l.add(20);
		l.add(30);
		l.add(40);
		l.add(50);
		Iterator<Integer> itr = l.iterator();
		while (itr.hasNext()) {
			System.out.println(itr.next());
			l.add(100);// java.util.ConcurrentModificationException
		}
		System.out.println(l);

	}

}
