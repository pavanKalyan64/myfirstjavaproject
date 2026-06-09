package com.multithreading;

public class TestRunable implements Runnable {

	public static void main(String[] args) {
		TestRunable t = new TestRunable();
		Thread t1=new Thread(t);
		t1.start();
	}

	@Override
	public void run() {
		for (int i = 0; i <= 5; i++) {
			System.out.println(i);
		}
		
	}

}
