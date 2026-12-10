package com.Collections;

import java.util.ArrayList;
import java.util.Collection;

public class HashCode {

	public static void main(String[] args) {
		
		Collection<Integer> c1 = new ArrayList<>();
		c1.add(10);
		c1.add(20);
		c1.add(30);
		
		Collection<Integer> c2 = new ArrayList<>();
		c2.add(10);
		c2.add(20);
		c2.add(30);
		
		Collection<String> c3 = new ArrayList<>();
		c3.add("AB");
		c3.add("A");
		System.out.println("AB".hashCode());  // in String the initial value is 0 for Integer the value is 1

		
		System.out.println(c1.hashCode());
		System.out.println(c2.hashCode());
		



	}

}
