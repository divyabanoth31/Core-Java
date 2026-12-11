package com.Collections;

import java.util.ArrayList;

public class MissingNumber {

	public static void main(String[] args) {

		ArrayList<Integer> list = new ArrayList<Integer>();
		
		list.add(101);
		list.add(102);
		list.add(105);
		list.add(106);
		

		for (int i = list.get(0); i <= list.get(list.size()-1); i++) {
			if (!list.contains(i)) {
				System.out.println("Missing number is: " + i);
			}
		}
	}
}