
package com.CheckedException;

import java.util.Scanner;

class InvalidNumberException extends Exception {
	InvalidNumberException(String message) {
		super(message);
	}
}

class InvalidLicenseNumberException extends Exception {
	InvalidLicenseNumberException(String message) {
		super(message);
	}
}

class InvalidAgeForRegistratonException extends Exception {
	InvalidAgeForRegistratonException(String message) {
		super(message);
	}
}

class DrivingTestNotQualifiedException extends Exception {
	DrivingTestNotQualifiedException(String message) {
		super(message);
	}
}

class InsufficientAmountException extends Exception {
	InsufficientAmountException(String message) {
		super(message);
	}
}

public class Vechile {

	public static void main(String[] args) throws InvalidNumberException {

		Scanner sc = new Scanner(System.in);

		try {

			System.out.println("Enter an age:");

			String a1 = sc.nextLine();

			if (a1.trim().isEmpty()) {
				throw new InvalidNumberException("Please enter a value");
			}

			int a = Integer.parseInt(a1);

			if (a <= 0) {
				throw new InvalidNumberException("Age must be positive");
			} else {
				System.out.println("Customer Age: " + a);
			}

			if (a >= 18) {
				System.out.println("Eligible");
			} else {
				throw new InvalidAgeForRegistratonException("Invalid age");
			}

			System.out.println("Enter a Licence Number");

			String s = sc.next();

			if (s.length() != 8) {
				throw new InvalidLicenseNumberException("Licence Number must be in 8 characters");
			} else {
				System.out.println("Qualified for Driving");
			}

			System.out.println("Enter true if you qualified Driving Test");

			boolean b = sc.nextBoolean();

			if (!b) {
				throw new DrivingTestNotQualifiedException("Not qualified for Driving");
			} else {
				System.out.println("Eligible for Driver");
			}

			System.out.println("Enter an amount");

			double d = sc.nextDouble();

			if (d < 1500) {
				throw new InsufficientAmountException("Insufficient Amount");
			} else {
				System.out.println("Amount Accepted");
			}

			System.out.println("Congratulations!");
			System.out.println("Your Driving License Registration is Successful.");

		} catch (InvalidNumberException e) {

			System.out.println(e.getMessage());

		} catch (InvalidAgeForRegistratonException e) {

			System.out.println(e.getMessage());

		} catch (InvalidLicenseNumberException e) {

			System.out.println(e.getMessage());

		} catch (DrivingTestNotQualifiedException e) {

			System.out.println(e.getMessage());

		} catch (InsufficientAmountException e) {

			System.out.println(e.getMessage());

		} finally {
			sc.close();
		}
	}
}
