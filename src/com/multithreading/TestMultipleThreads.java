package com.multithreading;

public class TestMultipleThreads extends Thread {

	private int value;

	TestMultipleThreads(int value) {
		this.value = value;
	}

	@Override
	public void run() {
		for (int i = 1; i <= 10; i++) {
			System.out.println(i + "*" + value + "=" + value * i);

		}
	}

	public static void main(String[] args) {
		TestMultipleThreads t1 = new TestMultipleThreads(2);
		t1.start();
//		try {
//			t1.join();
//		} catch (InterruptedException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
		TestMultipleThreads t2 = new TestMultipleThreads(3);
		t2.start();
		try {
			t1.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		TestMultipleThreads t3 = new TestMultipleThreads(5);
		t3.start();
//		try {
//			t2.join();
//		} catch (InterruptedException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}

		for (int i = 1; i <= 10; i++) {
			System.out.println("Main Thread:" + i);

		}

	}

}
