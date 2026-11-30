package com.ExceptionHandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ArithematicException1 {

	public static void main(String[] args) {
		System.out.println("Main method started");
		Scanner sc = new Scanner(System.in);
		
		try {
		System.out.println("Enter a number");
		int a = sc.nextInt();
		
		System.out.println("Enter b number");
		int b = sc.nextInt();
		
		int sum = a+b;
		int avg = sum/2;
		
		
		System.out.println("Sum is : " + sum);
		System.out.println("Average is : " + avg);
		}
		catch(ArithmeticException e){
			System.err.println(e.getMessage());
		}catch(InputMismatchException e){
			e.printStackTrace();
			System.err.println(e.getMessage());
		
		System.out.println("Main method Ended");
		}
	}
	
}
