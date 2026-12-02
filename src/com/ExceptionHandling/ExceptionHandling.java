package com.ExceptionHandling;

import java.util.Scanner;

public class ExceptionHandling {

	public static void main(String[] args) {
		System.out.println("Main method started");

		try {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter a name");
			String a = sc.next();

			System.out.println("Enter b name");
			String b = sc.next();

//			int a1 = Integer.parseInt(a);
//			int b1 = Integer.parseInt(b);
			
			double  d1 = Double.parseDouble(a);
			double d2 = Double.parseDouble(b);
			System.out.println(d1/d2);
//			System.out.println(a1 / b1);
		} catch (Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}

		try {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter c number ");
			int c = sc.nextInt();
			int[] c1 = new int[4];
			System.err.println(c1[c]);
			System.out.println("Enter c number ");

		} catch (ArrayIndexOutOfBoundsException e) {
			System.err.println(e.getMessage());
		}
		try {
			Scanner sc = new Scanner(System.in);
		} catch (NumberFormatException e) {
			System.out.println(e.getMessage());
			e.printStackTrace();

		}
	}
}
