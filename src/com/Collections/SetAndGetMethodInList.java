package com.Collections;

import java.util.ArrayList;
import java.util.List;

public class SetAndGetMethodInList {

	public static void main(String[] args) {
		
		List<String> list = new ArrayList<>();
		
		list.add("Divya");
		list.add("Yamuna");
		list.add("Trisha");
		list.add("Madavi");
		
		
		// set method
		list.set(2, "Priya");
//		list.set(20, "Arun");
		
		System.out.println(list);
		
		// get method
		for(int i = 0; i <list.size();i++) {
			System.out.println(list.get(i));
			
		}
		
		// remove(int index) method
		list.remove(2);
		System.out.println(list);
		
		// remove (object o ) method
		
		list.remove("Divya");
		System.out.println(list);
		
		
	

	}

}
