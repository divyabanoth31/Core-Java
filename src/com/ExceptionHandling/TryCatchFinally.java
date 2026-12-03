package com.ExceptionHandling;

public class TryCatchFinally {

	public static void main(String[] args) {
		System.out.println("Main method started");

		try {
			System.out.println("in try");
			System.out.println(10/0);

			try {
				System.out.println("in try 2");
			} catch (Exception e) {
				System.out.println("in catch2");
			try {
				System.out.println("in try 3");
				System.out.println(10/2);
			}catch(Exception e1) {
				System.out.println("in catch 3");	
			}
			finally {
				System.out.println("Finally -3 ");
			}
		   }
		} catch (Exception e) {
			System.out.println("in catch1");

		}
		finally {
			System.out.println("Finally-1 called");
		}
		System.out.println("Main method Ended");
	}

}
