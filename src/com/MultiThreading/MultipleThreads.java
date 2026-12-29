package com.MultiThreading;

class Student12 extends Thread {

	@Override
	public void run() {
		System.out.println("Student Thread");
	}

}

class Employee extends Thread {

	@Override
	public void run() {
		System.out.println("Employee Thraed");
	}
}

class TrafficSignal extends Thread {

	@Override
	public void run() {
		System.out.println("Signal Thread");
	}
}

public class MultipleThreads {
	public static void main(String[] args) {

		Student12 s = new Student12();
		Employee e = new Employee();
		TrafficSignal t = new TrafficSignal();
		
		s.start();
		e.start();
		t.start();
	}

}
