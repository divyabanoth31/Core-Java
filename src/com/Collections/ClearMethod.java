package com.Collections;

import java.util.ArrayList;
import java.util.Collection;

public class ClearMethod {

	public static void main(String[] args) {
		
		Collection<Integer> c1 = new ArrayList<>();
		c1.add(100);
		c1.add(99);
		c1.add(900);
		c1.add(10);
		c1.add(19);
		
		System.out.println("Before Clear" + c1);
		c1.clear();
		System.out.println("After clear" + c1);

	}

}
