package com.MultiThreading;

public class Student extends Thread {

	String name;
	int attendencePercentage;

	public static void main(String[] args) {

		Student s = new Student();
		s.name = "Divya";
		s.attendencePercentage = 100;
		Student s1 = new Student();

		s1.name = "Trisha";
		s1.attendencePercentage = 99;
		Student s2 = new Student();

		s2.name = "Yamuna";
		s2.attendencePercentage = 98;

		s1.start();
		s.start();
		s2.start();

	}

	@Override
	public void run() {
		System.out.println(name + " " + attendencePercentage);
	}

}
