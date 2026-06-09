package com.java8fea;

import java.util.ArrayList;
import java.util.List;

public class TestDemo {

	public static void main(String[] args) {
//		TestLamda l = 	() ->System.out.println("Pk");
//		l.display();

		List<String> names = new ArrayList<>();

		names.add("Pavan");
		names.add("Kalyan");
		names.add("Java");
		names.add("Lambda");

		// Using forEach with Lambda Expression
		names.forEach(name -> System.out.println(name));
	}
}
