package com.ExceptionHandling;

import java.util.Scanner;
import java.util.InputMismatchException;

public class InputmismatchException {

	public static void main(String[] args) {
		System.out.println("Main method Started");
		
		try {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int a = sc.nextInt();
		
		System.out.println("Enter b number");
		int b = sc.nextInt();
		
		System.out.println(a/b);
		
		}catch(InputMismatchException e) {
			e.printStackTrace();
			System.out.println(e.getMessage());
		}
		System.out.println("Main method ended");
	}

}
