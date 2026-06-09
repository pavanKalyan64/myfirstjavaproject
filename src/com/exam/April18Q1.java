package com.exam;

import java.util.ArrayList;
import java.util.List;

public class April18Q1 {

	public static void main(String[] args) {
		List<String> names = new ArrayList<>();
		names.add("Pavan");
		names.add("Kalyan");
		names.add("Vishnu");
		if (names.contains("Kalyan")) {
			System.out.println("Kalyan is Present");
		} else {
			System.out.println("Kalyan is not Present");
		}
	}

}
