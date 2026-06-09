package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class TestEmptyDemo {

	public static void main(String[] args) {
		Collection<Object> li = new ArrayList<>();

		System.out.println(li.isEmpty());

		if (li.isEmpty()) {
			li.add("Pavan");
		}
		System.out.println(li);

	}

}
