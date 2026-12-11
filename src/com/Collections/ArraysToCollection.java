package com.Collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

public class ArraysToCollection {

	public static void main(String[] args) {
	

		String[]  str = {"Divya","Trisha","Yamuna","Madavi"};
		Collection<Object> c1 = new ArrayList(Arrays.asList(str));
		c1.add(10);
		c1.add(10.0);
        System.out.println(c1);
        

	}
 
}
