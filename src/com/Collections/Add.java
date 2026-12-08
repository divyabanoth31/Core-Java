package com.Collections;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;

public class Add {

	public static void main(String[] args) {
		
		Collection<String> c = new ArrayList<String>();
		Map<String,Integer> m = new HashMap<>();
		
		
		c.add("Divay");
		c.add("Java");
		m.put("Trisha",23);
		m.put("Java",123);
		
		
		
		System.out.println(c);
		System.out.println(m);
		

	}

}
