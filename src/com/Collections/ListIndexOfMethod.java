package com.Collections;

import java.util.ArrayList;
import java.util.List;

public class ListIndexOfMethod {

	public static void main(String[] args) {
		
		
List<String> list = new ArrayList<>();
		
		list.add("Divya");
		list.add("Yamuna");
		list.add("Trisha");
		list.add("Madavi");
		list.add("Priya");
		list.add("Madhu");
		
		
		// index method
		int index = list.indexOf("Madavi");
		
		if(index != -1) {
			System.out.println("Index position:"+ index);
		}
		else {
			System.out.println("Student not found");
		}
		
		
		// size() method
		System.out.println("Before removal: " + list.size());
		list.remove(3);
		
		 System.out.println("After removal: " + list.size());
		
		for(int i = 0; i < list.size();i++) {
			System.out.println(list.get(i));
		}
	
	}

}
