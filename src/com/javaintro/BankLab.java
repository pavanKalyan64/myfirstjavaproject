package com.javaintro;

public class BankLab {
	int i;
	static int accountnumber = 12031;
	String holdername;
	Double balance;

	void display()

	{
		System.out.println(holdername);
		System.out.println(balance);
		System.out.println(accountnumber);
	}

	public static void main(String[] args) {
	 {
		 BankLab b = new BankLab();
		b.holdername="PavanKalayn";
		b.balance = 50000.0;
		b.display();
		 
	 }

	}

}
