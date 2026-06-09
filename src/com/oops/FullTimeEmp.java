package com.oops;

public class FullTimeEmp extends Employee {

	@Override
	public void calculate() {
		// Full-time salary = salary + bonus
		double totalSalary = getSal() + getBonus();

		System.out.println("FullTime Employee Salary: " + totalSalary);
	}

	public static void main(String[] args) {
		// 🔹 Full Time Employee
		Employee e1 = new FullTimeEmp();
		e1.setEid(32);
		e1.setEname("Kalyan");
		e1.setSal(30000);
		e1.setBonus(5000);

		System.out.println("--- FullTime Employee ---");
		System.out.println("ID: " + e1.getEid());
		System.out.println("Name: " + e1.getEname());
		e1.calculate();

	}
}