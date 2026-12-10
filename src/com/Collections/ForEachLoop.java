package com.Collections;

import java.util.ArrayList;
import java.util.Collection;

public class ForEachLoop {

	public static void main(String[] args) {
		Collection<String> c1 = new ArrayList<>();
		c1.add("Java");
		c1.add("Python");
		c1.add("Sql");
		c1.add("AI");
		c1.add("DSA");
		
		for(String s: c1) {
			System.out.println(s);
		}
	}

}
