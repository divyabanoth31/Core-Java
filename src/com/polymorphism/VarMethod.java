package com.polymorphism;

public class VarMethod {

	public static void main(String[] args) {

		addition(10, 20);
		addition(10, 20, 30);
		addition(10, 20, 30, 40);
		addition(10, 20, 30, 40);
		addition(10, 20, 30, 40, 50);
		addition(10, 20, 30, 40, 50, 60);
		addition(10, 20, 30, 40, 50, 60, 70);
		addition(10, 20, 30, 40, 50, 60, 70,80);
		addition(10, 20, 30, 40, 50, 60, 70,80,90);
		
		

	}
	
	public static void addition(int ... values) {
		int sum = 0;
		for(int i : values) {
			sum = sum + i;
		}
		System.out.println("Sum is:"+ sum);
	}

	private static void addition(int i, int j, int k, int l, int m, int n, int o) {
		System.out.println("Sum is : " + (i + j + k + l + m + n + o));

	}

	private static void addition(int i, int j, int k, int l, int m, int n) {
		System.out.println("Sum is : " + (i + j + k + l + m + n));

	}

	private static void addition(int i, int j, int k, int l, int m) {
		System.out.println("Sum is:" + (i + j + k + l + m));

	}

	public static void addition(int i, int j) {
		System.out.println("Sum is:" + (i + j));
	}

	public static void addition(int i, int j, int k) {
		System.out.println("Sum is:" + (i + j + k));
	}

	public static void addition(int i, int j, int k, int l) {
		System.out.println("Sum is :" + (i + j + k + l));
	}

}
