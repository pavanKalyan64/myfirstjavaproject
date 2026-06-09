package com.javaintro;

public class Bank {
	int i;
	String holdername;
	Double balance;
	static int accountnumber = 12031;

	{
		accountnumber++;
	}

	void display() {
		System.out.println(accountnumber);
		System.out.println(holdername);
		System.out.println(balance);

	}

	public static void main(String[] args) {
		Bank b = new Bank();
		b.holdername = "Pavan";
		b.balance = 2000.0;
		b.display();
		Bank b1 = new Bank();
		b1.holdername = "Kalyan";
		b1.balance = 3000.0;
		b1.display();

	}

}
