package com.Collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Comparabledemo2 {

	public static void main(String[] args) {
		
		Mobile m1 = new Mobile("Samsung", "S24 Ultra", "Black", 120000.0);
		Mobile m2 = new Mobile("Apple", "iPhone 16", "White", 80000.0);
		Mobile m3 = new Mobile("OnePlus", "12R", "Blue", 45000.0);
		Mobile m4 = new Mobile("Vivo", "V30", "Green", 35000.0);
		Mobile m5 = new Mobile("Oppo", "Reno 12", "Silver", 30000.0);
		Mobile m6 = new Mobile("Realme", "GT 6", "Black", 40000.0);
		Mobile m7 = new Mobile("Redmi", "Note 13", "Purple", 18000.0);
		Mobile m8 = new Mobile("Motorola", "Edge 50", "Grey", 28000.0);
		Mobile m9 = new Mobile("Nothing", "Phone 2", "Transparent", 35000.0);
		Mobile m10 = new Mobile("Google", "Pixel 9", "Pink", 75000.0);
		
		
		  List<Mobile> mobiles = new ArrayList<>();
		
	  System.out.println(mobiles.add(m1));
	  System.out.println(mobiles.add(m2));
	  System.out.println(mobiles.add(m3));
	  System.out.println(mobiles.add(m4));
	  System.out.println(mobiles.add(m5));
	  System.out.println(mobiles.add(m6));
	  System.out.println(mobiles.add(m7));
	  System.out.println(mobiles.add(m8));
	  System.out.println(mobiles.add(m9));
	  System.out.println(mobiles.add(m10));
	  
	  
	  System.out.println("Before Sorting:");
      for (Mobile m : mobiles) {
          System.out.println(m);
      }
      //Collections.sort() method is used to sort the elements in a collection.
      Collections.sort(mobiles);
	  System.out.println("After Sorting:");

      for (Mobile m : mobiles) {
          System.out.println(m);
      }
	}

	

	
}
