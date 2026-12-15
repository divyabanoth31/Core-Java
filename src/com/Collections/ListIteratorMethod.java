package com.Collections;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class ListIteratorMethod {

	public static void main(String[] args) {
		
		List<Integer> numbers = new ArrayList<>();
		numbers.add(10);
		numbers.add(20);
		numbers.add(30);
		numbers.add(50);
		numbers.add(40);
		numbers.add(60);
		numbers.add(70);

		ListIterator<Integer> lirt = numbers.listIterator();
		
		 while(lirt.hasNext()) {
			 System.out.println(lirt.next());
		 }
		
		// hasPrevoius and prevoius method
		
		while(lirt.hasPrevious()) {
			System.out.println(lirt.previous());
		}

	}

}
