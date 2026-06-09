package com.oops;

public class PersonalLoan extends Loan {

	public static void main(String[] args) {
		System.out.println("Main Method Started!");
		System.out.println("IDIAN BANK Personal Loan Banking");

		PersonalLoan p1 = new PersonalLoan();
		String customerName = p1.getCustomerName();

		System.out.println("Customer Name: " + customerName);
		double Salary = p1.getCustomerSalary();
		int Age = p1.getAge();

		int Cibil = p1.getCiblilScore();

		if (Salary > 600000.00 && Age > 25 && Cibil > 750 && Cibil < 900 && isValidMobile() && isValidAadhar()
				&& isValidPan()) {
			System.out.println("Heartly Congratulations You are Eligible For Personal Loan");

			System.out.println("Loan Interest is: " + p1.getRoi());
		} else {
			System.out.println("Sorry!! Your Personal Loan is Rejected ");
		}

		System.out.println("Main Method Ended..");
	}

}
