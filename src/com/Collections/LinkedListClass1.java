package com.Collections;

import java.util.LinkedList;
import java.util.List;

public class LinkedListClass1 {

	public static void main(String[] args) {
		
		List<Integer> list = new LinkedList<>();
		
		list.add(10);
		list.add(30);
		list.add(40);
		list.add(50);
		list.add(60);
		
		System.out.println(list);
		
		
		list.addLast(50);
		System.out.println(list);
		

		System.out.println("First element is :"+ list.getFirst());
		
	
		System.out.println("Last element is :"+ list.getLast());
		
	
		System.out.println("Revome First element is :"+ list.removeFirst());
		
		
		System.out.println("Revome Last element is :"+ list.removeLast());
	}

}
