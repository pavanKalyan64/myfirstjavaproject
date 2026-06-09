package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class TestEqualsDemo {

	public static void main(String[] args) {
		Collection<String> str = new ArrayList<>();
		str.add("Pavan");

		Collection<String> str1 = new ArrayList<>();
		str1.add("Pavan");
		System.out.println(str1.equals(str));
	}

}
