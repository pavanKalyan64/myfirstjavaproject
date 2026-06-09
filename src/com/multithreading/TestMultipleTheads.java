package com.multithreading;

class Thread1 implements Runnable {

	@Override
	public void run() {
		System.out.println(Thread.currentThread());
		for (int i = 0; i <= 10; i++) {
			if (i % 2 == 0) {
				System.out.println("Thread1: " + i);
			}

		}
	}
}

class Thread2 implements Runnable {
	@Override
	public void run() {
		System.out.println(Thread.currentThread());
		for (int i = 5; i < 10; i++) {
			if (i % 2 == 1) {
				System.out.println("Thread2: " + i);
			}

		}
	}
}

public class TestMultipleTheads {

	public static void main(String[] args) {

		Thread t1 = new Thread(new Thread1());
		t1.start();
		Thread t2 = new Thread(new Thread2());

		
		t2.start();
	}
}