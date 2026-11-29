package com.polymorphism;

public class Student {
	
	public void display(String name) {
		System.out.println("Name is :"+ name);
	}
	
	public void display(String name, int age) {
		System.out.println("Age is:"+ age);
	}
	
	public void display(String name, int age, double marks) {
		System.out.println("Marks is:"+ marks);
	}

	public static void main(String[] args) {
		Student s = new Student();
		s.display("Divya");
		s.display("Divya", 21);
		s.display("Divya", 21, 100.0);

	}

}
