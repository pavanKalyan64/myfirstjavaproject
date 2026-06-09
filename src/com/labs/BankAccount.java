package com.labs;

class Bank {
	String AccountName;
	long AccountNumber;
	String Password;
	static double Balance;

	void CreateAccount(String AccountName, long AccountNumber, String Password, double Balance) {
		this.AccountName = AccountName;
		this.AccountNumber = AccountNumber;
		this.Password = Password;
		this.Balance = Balance;

		System.out.println("AccountName:" + AccountName);
		System.out.println("AccountNumber:" + AccountNumber);
		System.out.println("Password:" + Password);
		System.out.println("Balance:" + Balance);

	}

	double Deposit(double deposite) {
//		double depo=10000;
		Balance = Balance + deposite;
		System.out.println("Balance After Deposite: " + Balance);
		return Balance;

	}

	double Withdraw(double withdraw) {
		Balance = Balance - withdraw;
		System.out.println("Balane After Withdraw:" + Balance);

		return Balance;

	}

	static void BalenceEnquiry() {

		double BalenceEnquiry = Balance;
		System.out.println("Available Balance: " + BalenceEnquiry);


	}
}

public class BankAccount {

	public static void main(String[] args) {
		Bank b = new Bank();
		b.CreateAccount("PavanKalyan", 696393751808l, "Pavan@11", 50000.00);
		b.Deposit(10000);
		b.Withdraw(1000);
		Bank.BalenceEnquiry();
	}

}
