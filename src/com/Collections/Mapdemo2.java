package com.Collections;

import java.util.HashMap;
import java.util.Map;

public class Mapdemo2 {

	public static void main(String[] args) {

   Map<String, Integer> map = new HashMap<>();
   
   map.put("Java",1);
   map.put("Python",1);
   map.put("Java",3);
   
   System.out.println(map);
   
   for(Map.Entry<String, Integer> m:map.entrySet()) {
	   if(m.getValue()>=1) {
		   System.out.println(m.getKey()+" "+m.getValue());

	   }
   }
   

	}

}
