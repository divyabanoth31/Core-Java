package com.Collections;

import java.util.HashMap;
import java.util.Map;

public class MapDemo3 {

	public static void main(String[] args) {
		
	Map<String, String> map = new HashMap<>();
	
	map.put("AP","Andra Pradesh");
	map.put("KA", "Bangalore");
	map.put("TN", "Chennai");
	map.put("KL", "Thiruvananthapuram");
	map.put("MH", "Mumbai");
	map.put("UP", "Lucknow");
	map.put("MP", "Bhopal");
	map.put("RJ", "Jaipur");
	map.put("GA", "Panaji");
	
	
//	System.out.println(map.put("AP", "Amaravathi")); // Andra Pradesh
//	System.out.println(map.put("Ts", "Telangana")); // null if we print map then it shows the output Telanagana.
//	System.out.println(map.get("Dl")); // null 
//	System.out.println(map.get("AP")); 
//	System.out.println(map.remove("KL"));
	System.out.println(map.containsKey("DL")); // False
	System.out.println(map.containsKey("TN")); // True
	
	System.out.println(map);

	}

}
