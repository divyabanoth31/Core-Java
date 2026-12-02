package com.ExceptionHandling;

class Animal{
	
}

class Dog extends Animal{
	
}

public class ClassCastexception {

	public static void main(String[] args) {
		System.out.println("Main method started");
		
		try {
		Animal a = new Animal();
		
		Dog d = new Dog();
		
		Animal a1 = new Dog();
		
		Dog d1 = (Dog) new Animal();
		System.out.println("Typecasting completed");
		
		}catch(ClassCastException e){
			e.printStackTrace();
			System.out.println(e.getMessage());
		}
		System.out.println("Main method ended");

	}

}
