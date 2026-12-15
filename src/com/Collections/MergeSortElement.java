package com.Collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MergeSortElement {

	public static void main(String[] args) {
		
		List<Integer> list1 = new ArrayList<>();
		list1.add(1);
		list1.add(3);
		list1.add(5);
		
		List<Integer> list2 = new ArrayList<>();
		list2.add(2);
		list2.add(4);
		list2.add(6);
		
		List<Integer> merged = new ArrayList<>();
//		merged.addAll(list1);
//		merged.addAll(list2);
		
		for(int i = 0; i < list1.size(); i++) {
			merged.add(list1.get(i));
		}
		
		for(int i = 0; i <list2.size();i++) {
			merged.add(list2.get(i));
		}
		
		Collections.sort(merged);
		
		System.out.println(merged);

	}

}
