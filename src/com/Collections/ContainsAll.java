package com.Collections;

import java.util.ArrayList;
import java.util.Collection;

public class ContainsAll {

	public static void main(String[] args) {
		
		Collection<Integer> c1 = new ArrayList<>();
		c1.add(10);
		c1.add(20);
		c1.add(30);
		c1.add(40);
		c1.add(50);
		
		Collection<Integer> c2 = new ArrayList<>();
		c2.add(20);
		c2.add(40);
		c2.add(50);
		c2.add(100);
		
		System.out.println(c1.containsAll(c2));

	}

}
