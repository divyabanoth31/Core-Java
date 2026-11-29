package com.polymorphism;

public class Calculator {
	
	
	public void add() {
		System.out.println("no arg method called");
	}

	public void add(int a) {
		System.out.println("Addition:"+ 10);
	}
	
	public void add(int a , int b) {
		System.out.println("Adition:"+ (a+b));
	}
	
	public void add(int a, int b, int c) {
		System.out.println("Addition:"+ ((a+b+c)));
	}
	
	public void add(int a, double b) {
		System.out.println("Addition:"+ (a+b));
	}
	
	
	public static void main(String[] args) {
		Calculator c = new Calculator();
		c.add();
		c.add(10);
		c.add(20, 10);
		c.add(20, 10, 30);
		c.add(10, 20.0);
	
		

	}

}
