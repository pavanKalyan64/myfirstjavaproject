package com.oops;

public class HomeLoan extends Loan {

	public static void main(String[] args) {
		System.out.println("Main Method Started!");

		System.out.println("INDIAN BANK Home Loan");

		HomeLoan h1 = new HomeLoan();

		String CustomerName = h1.getCustomerName();
		System.out.println("Customer Name is: " + CustomerName);

		int Age = h1.getAge();
		double Salary = h1.getCustomerSalary();
		int Cibil = h1.getCiblilScore();

		if (Salary > 800000.00 && Age > 30 && Cibil > 750 && Cibil < 900 && isValidMobile() && isValidAadhar()
				&& isValidPan()) {
			System.out.println("Heartly Congratulations You are Eligible For Home Loan");

			System.out.println("Home Loan Interest is :" + h1.getRoi());
		} else {
			System.out.println("Sorry!! Your Home Loan is Rejected ");
		}

	}

}
