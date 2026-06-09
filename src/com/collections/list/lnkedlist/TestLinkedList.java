package com.collections.list.lnkedlist;

import java.util.LinkedList;
import java.util.List;

public class TestLinkedList {

	public static void main(String[] args) {

		List<Integer> l = new LinkedList<>();

		l.add(10);
		l.add(20);
		l.add(30);
		l.add(40);
		l.addFirst(50);
		l.addLast(100);
		System.out.println(l);

		System.out.println(l.getFirst());
		System.out.println(l.getLast());
	}

}
