package com.multithreading;

class Resourse {
	int i = 0;
	boolean status = false;

	synchronized void put(int i) {
		while (status) {
			try {
				wait();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		this.i = i;
		System.out.println("PUT :" + i);
		status = true;
		notify();

	}

	synchronized void get() {
		while (!status) {
			try {
				wait();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		System.out.println("GET: " + i);
		status = false;
		notify();
	}

}

class Producer implements Runnable {
	Resourse r;

	public Producer(Resourse r) {
		this.r = r;
		Thread t = new Thread(this, "Producer");
		t.start();

	}

	@Override
	public void run() {
		int i = 0;
		while (true) {

			try {
				r.put(i++);
				Thread.sleep(500);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

}

class Consumer implements Runnable {
	Resourse r;

	public Consumer(Resourse r) {
		this.r = r;
		Thread t = new Thread(this, "Consumer");
		t.start();
	}

	@Override
	public void run() {

		while (true) {
			try {
				r.get();
				Thread.sleep(500);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

}

public class TsetProceducerConsumer {

	public static void main(String[] args) {
		Resourse r = new Resourse();
		Producer p = new Producer(r);
		Consumer c = new Consumer(r);

	}

}
