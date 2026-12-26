package com.Collections;

import java.util.Stack;

public class StackClass2 {

	public static void main(String[] args) {
		
		Stack<String> str = new Stack<>();
		
		str.push("Java");
		str.push("SQL");
		str.push("Html");
		
		System.out.println("Before the pop:"+ str);
		
		str.pop();
		
		System.out.println("After Pop:"+ str);
		

	}

}
