package com.Collections;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ListSortingMethods {

	public static void main(String[] args) {
		
		List<Integer> numbers = new ArrayList<>();
		numbers.add(10);
		numbers.add(70);
		numbers.add(50);
		numbers.add(20);
		numbers.add(40);
		numbers.add(60);
		numbers.add(30);
		
		//Sort in natural order
		
		numbers.sort(Comparator.naturalOrder());
		System.out.println(numbers);
		
		// sort in reverse order
		
		numbers.sort(Comparator.reverseOrder());
		System.out.println(numbers);
		
		// subList return list so
		
		List<Integer> numbersSub = numbers.subList(3, 6);
		System.out.println(numbersSub);

	}

}
