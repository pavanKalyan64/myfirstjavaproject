package com.multithreading;

public class TestSleep extends Thread {

	 int value;

	 TestSleep(int value) {
		this.value = value;
	}

	@Override
	public void run() {
		
		for (int i = 1; i < 5; i++) {
			System.out.println(i + "*" + value + "=" + i * value);
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				System.out.println("Thread inturrepted");
			}
		}
		

	}

	public static void main(String[] args) {
		TestSleep t = new TestSleep(2);
		t.start();
		t.interrupt();
		

	}

}
