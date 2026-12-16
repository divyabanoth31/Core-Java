package com.Collections;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.ListIterator;

public class ArratListClass1 {

	public static void main(String[] args) {
		
		List<Integer> list = new ArrayList<>();
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		list.add(50);
		
		System.out.println(list);
		
		System.out.println(list.size());
		System.out.println(list.set(2, 100));
		System.out.println(list);
		System.out.println(list.remove(1));
		System.out.println(list);
		
		System.out.println();
		
		list.sort(Comparator.reverseOrder());
		System.out.println(list);
		
		ListIterator<Integer> litr =  list.listIterator();
		
		while(litr.hasNext()) {
			System.out.println(litr.next());
		}
		
		

	}

}
