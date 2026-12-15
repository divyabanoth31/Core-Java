package com.Collections;

import java.util.ArrayList;
import java.util.List;

public class ListAddMethod {

	public static void main(String[] args) {
		
		List<String> list = new ArrayList<>();
		list.add("Divya");
		list.add("Thrisha");
		list.add("madavi");
		list.add("Yamuna");
		list.add("Priya");
		
		// Add method
		list.add(2, "Priyanka");
		System.out.println(list);
		
		
		List<Integer> list1 = new ArrayList<>();
		list1.add(10);
		list1.add(20);
		list1.add(30);
		
		List<Integer> list2 = new ArrayList<>();
		list2.add(40);
		list2.add(50);
		list2.add(60);
		
		//addAll method
		List<Integer> list3 = new ArrayList<>();
		list3.addAll(list1);
		list3.addAll(list2);
		
		System.out.println(list3);
		
		
	// addAll(int index, e element)
		
		list1.addAll(1, list2);
		System.out.println(list1);
		
		
		

	}

}
