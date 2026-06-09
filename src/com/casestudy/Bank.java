package com.casestudy;

public class Bank {
	double Balance;

	double deposite(double amount) {
		Balance = Balance + amount;
		System.out.println("Amount After deposite: " + Balance);
		return Balance;

	}

	double withdraw(double amount) {
		Balance = Balance - amount;
		System.out.println("Amount After Withdraw: " + Balance);
		return Balance;

	}

	static double balanceEnquiry(Bank acc) {
		System.out.println("Available balance: " + acc.Balance);
		return acc.Balance;
	}

	public static void main(String[] args) {

	}

	public class BankAccount {

		public static void main(String[] args) {

			Bank b = new Bank();

			b.deposite(1000);
			b.withdraw(200);

			Bank.balanceEnquiry(b);
		}
	}

}
