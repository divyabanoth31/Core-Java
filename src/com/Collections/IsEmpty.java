package com.Collections;

import java.util.ArrayList;
import java.util.Collection;

public class IsEmpty {

	public static void main(String[] args) {
		
		Collection<String> c1 = new ArrayList<>();
		c1.add("Divya");
		
		if(c1.isEmpty()) {
		c1.add("Java");
		c1.add("Python");
		c1.add("Sql");
		c1.add("AI");
		c1.add("DSA");
	}	
		System.out.println(c1);
		
		
		

	}

}
