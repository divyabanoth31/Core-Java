package com.ExceptionHandling;

import java.util.Scanner;

public class ArrayIndexOutOfBoundexception  {

	public static void main(String[] args) {
		
		try {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter c number ");
		int c = sc.nextInt();
		int[] c1 = new int[4];
		System.err.println(c1[c]);System.out.println("Enter c number ");
		
		
		}catch(ArrayIndexOutOfBoundsException e) {
			System.err.println(e.getMessage());
		}
	}

}
