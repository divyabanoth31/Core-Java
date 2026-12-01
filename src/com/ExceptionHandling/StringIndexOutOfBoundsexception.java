package com.ExceptionHandling;

import java.util.Scanner;

public class StringIndexOutOfBoundsexception {

	public static void main(String[] args) {
		
		try {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter a length");
			 String s = sc.next();
			String s1 = "Java is Simple";
			
			System.out.println(s1.charAt(15));
			
		}catch(StringIndexOutOfBoundsException e) {
			System.err.println(e.getMessage());
		}

	}

}
