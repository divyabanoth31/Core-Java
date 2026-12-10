package com.Collections;

import java.util.ArrayList;
import java.util.Collection;

public class EqualsMethod {

	public static void main(String[] args) {
		
		Collection<String> c1 = new ArrayList<>();
		c1.add("Java");
		c1.add("Python");
		c1.add("Sql");
		
		Collection<String> c2 = new ArrayList<>();
		c2.add("Sql");
		c2.add("Java");
		c2.add("Python");
		
		

		System.out.println(c1.equals(c2));


	}

}
