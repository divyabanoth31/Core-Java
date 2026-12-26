package com.MultiThreading;

public class Student1 implements Runnable {
	String name;
	double attendence;

	public Student1(String name, double attendence) {
		super();
		this.name = name;
		this.attendence = attendence;
	}

	@Override 
	public void run() {
		System.out.println(name + " " + attendence);
	}

	public static void main(String[] args) {

		Student1 s = new Student1("Divya", 100);
		Student1 s1 = new Student1("Thrisha", 99);
		Student1 s2 = new Student1("Yamuna", 90);

		Thread t1 = new Thread(s);
		Thread t2 = new Thread(s1);
		Thread t3 = new Thread(s2);

		t1.start();
		t2.start();
		t3.start();

	}

}
