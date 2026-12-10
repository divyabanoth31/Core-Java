package com.Collections;

import java.util.ArrayList;
import java.util.Collection;

public class Contains {

	public static void main(String[] args) {
	
		Collection<Integer> c1 = new ArrayList<>();
		c1.add(10);
		c1.add(20);
		c1.add(30);
		c1.add(40);
		c1.add(50);
		
		System.out.println(c1);
		
		System.out.println(c1.contains(30));
		System.out.println(c1.contains(100));
		

	}

}
