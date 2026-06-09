package com.projects.Atm;

import java.util.Scanner;

public class Atm {

	public Atm() {
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		UserAtm[] users = new UserAtm[4];
		users[0] = new UserAtm("Pavan", 9100576964L, 40000.0, 1122);
		users[1] = new UserAtm("Vishnu", 8178443083L, 50000.0, 3344);
		users[2] = new UserAtm("Bharath", 9603745887L, 60000.0, 5566);
		users[3] = new UserAtm("Kalyan", 9553066986L, 70000.0, 7788);

		System.out.println("Enter Your Name");
		String name = sc.next();

		System.out.println("Enter Your Pin");
		int pin = sc.nextInt();
		boolean status = false;
		if (!status) {
			System.out.println("Invalid Name or PIN");
		}
		UserAtm u = null;
		for (UserAtm user : users) {
			if (user.getName().equals(name) && user.getPin() == pin) {
				u = user;
				status = true;
				break;
			}
		}

		if (status) {
			System.out.println("Welcome To SBI Banking");
			boolean flag = true;
			AtmImplemented atm = new AtmImplemented(u);
			while (flag) {
				System.out.println();
				System.out.println("1. Check Balance\n2. Withdraw\n3.Deposite\n4.Pin Change\n5.Exit");

				int ch = sc.nextInt();
				switch (ch) {
				case 1:
					atm.checkBalance();
					break;
				case 2:
					atm.withdraw();
					break;
				case 3:
					atm.deposit();
					break;

				case 4:
					atm.pinChange();
					break;
				case 5:
					flag = false;
					System.out.println("Thank you for using SBI ATM");
					break;
				default:
					System.out.println("Invalid Input");
				}
			}
		}

	}

}
