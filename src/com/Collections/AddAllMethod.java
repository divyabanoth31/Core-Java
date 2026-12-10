package com.Collections;

import java.util.ArrayList;
import java.util.Collection;

public class AddAllMethod {

	public static void main(String[] args) {
		
		Collection<String> c1 = new ArrayList<>();
		c1.add("Java");
		c1.add("Python");
		c1.add("Sql");
		
		Collection<String> c2 = new ArrayList<>();
		c2.add("Html");
		c2.add("Css");
		
		Collection<String> c3 = new ArrayList<>();
		c3.addAll(c1);
		c3.addAll(c2);
		
		System.out.println(c3);
		
		
		

	}

}
