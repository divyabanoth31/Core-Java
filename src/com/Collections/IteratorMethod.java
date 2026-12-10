package com.Collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class IteratorMethod {

	public static void main(String[] args) {

		Collection<String> c1 = new ArrayList<>();
		c1.add("Java");
		c1.add("Python");
		c1.add("Sql");
		c1.add("AI");
		c1.add("DSA");

		Iterator<String> itr = c1.iterator();

		while (itr.hasNext()) {
//			System.out.println(itr.next());
			String value = itr.next();
			if (value.equals("Sql")) {
				itr.remove();
			} else {
				System.out.println(value);
			}
		}
	}
}
