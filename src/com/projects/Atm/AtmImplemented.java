package com.projects.Atm;

import java.util.Scanner;

public class AtmImplemented implements AtmMethos {
	Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {

	}

	UserAtm u;

	AtmImplemented(UserAtm u) {
		this.u = u;
	}

	@Override
	public void checkBalance() {
		System.out.println("Available Balance: " + u.getBalance());
	}

	@Override
	public void withdraw() {
	    System.out.println("Enter amount:");
	    double amount = sc.nextDouble();

	    if (amount <= u.getBalance()) {
	        u.setBalance(u.getBalance() - amount); 
	        System.out.println("Withdraw successful");
	        System.out.println("Remaining Balance: " + u.getBalance());
	    } else {
	        System.out.println("Insufficient Balance");
	    }
	}

	@Override
	public void deposit() {
	    System.out.println("Enter amount:");
	    double amount = sc.nextDouble();

	    u.setBalance(u.getBalance() + amount);
	    System.out.println("Deposit successful");
	    System.out.println("Current Balance: " + u.getBalance());
	}

	@Override
	public void pinChange() {
	    System.out.println("Enter old PIN:");
	    int oldPin = sc.nextInt();

	    if (u.getPin() == oldPin) {
	        System.out.println("Enter new PIN:");
	        int newPin = sc.nextInt();

	        u.setPin(newPin);
	        System.out.println("PIN changed successfully");
	    } else {
	        System.out.println("Incorrect old PIN");
	    }
	}


}
