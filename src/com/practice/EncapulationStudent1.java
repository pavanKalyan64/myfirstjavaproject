package com.practice;

public class EncapulationStudent1 {

	public static void main(String[] args) {

		EncapulationStudent e = new EncapulationStudent();

		e.setRoll(34);
		e.setName("Pavan Kalyan");
		e.setModule("Jfs");
		e.setMarks(99);

		System.out.println(e.getRoll());
		System.out.println(e.getName());
		System.out.println(e.getModule());
		System.out.println(e.getMarks());
	}

}
