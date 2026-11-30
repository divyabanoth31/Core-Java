package com.ExceptionHandling;


import java.util.InputMismatchException;
import java.util.Scanner;

public class ArithematicException {

	public static void main(String[] args) {
		System.out.println("Main method started");
		
		try {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int a = sc.nextInt();
		
		System.out.println("Enter b number");
		int b = sc.nextInt();
		System.out.println(a / b);
		}
		catch(ArithmeticException e) {
			e.printStackTrace();
			System.err.println(e.getMessage());			
		}
		catch(InputMismatchException e) {
			e.printStackTrace();
			
		}
	
		
	  System.out.println("Main method ended");
		

	}

}
