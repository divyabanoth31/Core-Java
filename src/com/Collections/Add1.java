package com.Collections;

import java.util.ArrayList;
import java.util.Collection;

public class Add1 {

	public static void main(String[] args) {
		
		Collection<Integer> c = new ArrayList<>();
		
		c.add(100);
		c.add(21);
		c.add(22);
		c.add(99);
		c.add(24);
		c.add(78);
		c.add(10);
		
		System.out.println(c);
		
		for(Integer n : c) {
			if(n % 2 == 0) {
			System.out.println(n);
		}
		}	

		for(Integer n: c ) {
			if (n % 2 != 0) {
				System.out.println(n);
				
			}
		}
		
	}

}
