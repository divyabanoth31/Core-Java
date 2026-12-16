package com.Collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class CopyOnWriterListClass1 {

	public static void main(String[] args) {
		
		List<Integer> list = new CopyOnWriteArrayList<>();
		
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		
		System.out.println(list);
		
		// Iterator:
		
		Iterator<Integer> litr = list.listIterator();
		
		while(litr.hasNext()) {
			System.out.println(litr.next());
			list.add(100);
		}
        System.out.println(list);
	}

}
