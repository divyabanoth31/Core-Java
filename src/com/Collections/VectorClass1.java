package com.Collections;

import java.util.Enumeration;
import java.util.List;
import java.util.Vector;

public class VectorClass1 {

	public static void main(String[] args) {
		
		Vector<Integer> v = new Vector<>();
		
		v.addElement(10);
		v.addElement(20);
		v.addElement(30);
		v.addElement(40);
		v.addElement(50);
		v.addElement(60);
		v.addElement(70);
		v.addElement(80);
		
		
		System.out.println(v);
		System.out.println(v.size());
		System.out.println(v.removeElement(20));
		System.out.println(v.firstElement());
		System.out.println(v.capacity());
		v.addElement(90);
		v.addElement(100);
		v.addElement(110);
		v.addElement(120);
		v.addElement(130);
		System.out.println(v.capacity());
	    System.out.println(v);
		
		// to iterate we use enumeration.
	    
	    Enumeration<Integer> en = v.elements();
	    while(en.hasMoreElements()) {
	    	    System.out.println(en.nextElement());
	    }
	}

}
