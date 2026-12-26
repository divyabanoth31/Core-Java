package com.MultiThreading;

public class MyThread1 extends Thread {

	public void run() {

		try {
			
			System.out.println("Red Signal");
			Thread.sleep(5000);

			System.out.println("Yellow Signal");
			Thread.sleep(2000);

			System.out.println("Green Signal");
			Thread.sleep(5000);

			System.out.println();

		} catch (Exception e) {
			System.out.println(e);
		}

	}

	public static void main(String[] args) {

		MyThread1 t = new MyThread1();

		t.start();

	}
}