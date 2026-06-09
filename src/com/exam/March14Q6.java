package com.exam;

class Main {

	private int id;
	private String name;
	private int marks;

	// setters
	public void setId(int id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setMarks(int marks) {
		this.marks = marks;
	}

	// getters
	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public int getMarks() {
		return marks;
	}
}

public class March14Q6 {

	public static void main(String[] args) {

		Main m = new Main();

		m.setId(101);
		m.setName("Ravi");
		m.setMarks(90);

		System.out.println(m.getId());
		System.out.println(m.getName());
		System.out.println(m.getMarks());
	}
}