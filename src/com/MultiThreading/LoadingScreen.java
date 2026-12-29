package com.MultiThreading;

class Thread1 extends Thread {

	@Override
	public void run() {
		try {
			for(int i = 1; i <= 5; i++) {
			System.out.println("Loading..");
			Thread.sleep(5000);
			}	
		} catch (Exception e) {
			System.out.println(e);
		}
	}

}

class Thread2 extends Thread {
	@Override
	public void run() {
		try {
			for(int i = 1; i <= 3; i++) {
			System.out.println("Please wait...");
			Thread.sleep(2000);
			}	
		} catch (Exception e) {
			System.out.println(e);
		}
	}

}

public class LoadingScreen {

	public static void main(String[] args) {

		Thread1 t1 = new Thread1();
		t1.start();
		Thread2 t2 = new Thread2();
		t2.start();

	}

}
