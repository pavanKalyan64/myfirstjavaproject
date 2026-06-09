package com.projects.Atm;

public class UserAtm {

    private String name;
    private long accno;
    private double balance;
    private int pin;

    public UserAtm(String name, long accno, double balance, int pin) {
        this.name = name;
        this.accno = accno;
        this.balance = balance;
        this.pin = pin;
    }

    public String getName() {
        return name;
    }

    public long getAccno() {
        return accno;
    }

    public void setAccno(long accno) {
        this.accno = accno;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public int getPin() {
        return pin;
    }

    public void setPin(int pin) {
        this.pin = pin;
    }
}