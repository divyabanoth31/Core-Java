package com.CustomException;

import java.util.Scanner;

class InvalidBalanceException extends Exception{
	InvalidBalanceException(String message){
		super(message);
	}
}

class InvalidAmountException extends Exception{
	InvalidAmountException(String message){
		super(message);
	}
}

class InsufficientBalanceException extends Exception{
	InsufficientBalanceException(String message){
		super(message);
	}
}

public class Balance {
	
	

	public static void main(String[] args)   {
		Scanner sc = new Scanner(System.in);
		
		try {
			System.out.println("Enter your account balance");
			double d = sc.nextDouble();
			
			if(d <=0) {
				throw new InvalidBalanceException("Enter correct amount");
			}else{
				System.out.println("You Enter correct amount");
			}
			
			System.out.println("Enter withdrawal amount");
			double d1 = sc.nextDouble();
			
			if(d1 <=0) {
				throw new InvalidAmountException("Enter correct amount");
			}else {
				System.out.println("You Enter correct amount");
			}
			
			if(d1 > d) {
				throw new InsufficientBalanceException("Enter correct amount");
			}else {
				System.out.println("You Enter correct amount");
			}
			
			
			double remainingBalance = d - d1;
			System.out.println("Remaining Balance: " + remainingBalance);
			
		}catch(InvalidBalanceException e) {
			System.out.println(e.getMessage());		
		}catch(InvalidAmountException e) {
			System.out.println(e.getMessage());
		}catch(InsufficientBalanceException e) {
			System.out.println(e.getMessage());
		}
		

	}

}
