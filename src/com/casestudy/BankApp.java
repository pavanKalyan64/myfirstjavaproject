package com.casestudy;


import java.util.Scanner;

class Bank1 {
    double balance = 5000; // initial balance

    // Check Balance
    public void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }

    // Deposit
    public void deposit(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount cannot be negative");
        }
        balance += amount;
        System.out.println("Deposited Successfully!");
    }

    // Withdraw
    public void withdraw(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount cannot be negative");
        }
        if (amount > balance) {
            throw new ArithmeticException("Insufficient Balance");
        }
        balance -= amount;
        System.out.println("Withdraw Successful!");
    }
}

public class BankApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Bank1 b = new Bank1();

        try {
            System.out.println("1.Check Balance\n2.Deposit\n3.Withdraw");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    b.checkBalance();
                    break;

                case 2:
                    System.out.println("Enter amount:");
                    double d = sc.nextDouble();
                    b.deposit(d);
                    break;

                case 3:
                    System.out.println("Enter amount:");
                    double w = sc.nextDouble();
                    b.withdraw(w);
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Invalid input (Enter numbers only)");
        }

        sc.close();
    }
}
