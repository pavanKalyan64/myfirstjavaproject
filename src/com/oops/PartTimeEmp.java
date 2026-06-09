package com.oops;

public class PartTimeEmp extends Employee {
	@Override
	public void calculate() {
		double total = getSal() * 300; // salary treated as hours
		System.out.println("PartTime Salary: " + total);
	}

	public static void main(String[] args) {
		// 🔹 Part Time Employee
		Employee e2 = new PartTimeEmp();
		e2.setEid(34);
		e2.setEname("Pavan");
		e2.setSal(5); // hours

		System.out.println("\n--- PartTime Employee ---");
		System.out.println("ID: " + e2.getEid());
		System.out.println("Name: " + e2.getEname());
		e2.calculate();
	}
}