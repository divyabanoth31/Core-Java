package com.Collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;

public class ToArrayCollectionToArray {

	public static void main(String[] args) {
		

		Collection<String> c1 = new ArrayList<>();
		c1.add("Java");
		c1.add("HTML");
		c1.add("Sql");
		c1.add("Python");
		c1.add("CSS");
		
		Object[] obj = c1.toArray();
		for(Object o: obj) {
			System.out.println(o);
		}
		
		System.out.println(c1.size());
		
	}

}
