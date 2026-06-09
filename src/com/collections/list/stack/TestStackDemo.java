package com.collections.list.stack;

import java.util.Stack;

public class TestStackDemo {

	public static void main(String[] args) {
		Stack<String> s = new Stack<>();

		s.push("Pavan");
		s.push("Vishnu");
		s.push("Bharath");
		s.push("Kalyan");
		s.push("Suresh");
		s.push("Yeswanth");
		System.out.println(s);
		System.out.println(s.pop());
		System.out.println(s.peek());
		System.out.println(s.search("Kalyan"));

	}

}
