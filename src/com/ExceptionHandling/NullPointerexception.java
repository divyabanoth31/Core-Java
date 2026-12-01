package com.ExceptionHandling;

import java.util.Scanner;

public class NullPointerexception {

	public static void main(String[] args) {

		try {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter a Name");
			String s = null;
			System.out.println(s.length());
		} catch (NullPointerException e) {
			System.err.println(e.getMessage());

		}
	}
}
