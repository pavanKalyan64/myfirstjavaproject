package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class TestRemoveAll {

	public static void main(String[] args) {

		Collection<String> name1 = new ArrayList<>();
		name1.add("Pavan");
		name1.add("Kalyan");
		name1.add("pk");
		name1.add("kp");

		Collection<String> name2 = new ArrayList<>();
		name2.add("Bharath");
		name2.add("Vishnu");

		Collection<String> name = new ArrayList<>();
		name.addAll(name1);
		name.addAll(name2);
		
		name.removeAll(name1);
		System.out.println(name);

	}

}
