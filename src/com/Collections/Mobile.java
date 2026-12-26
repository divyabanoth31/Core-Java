package com.Collections;

public class Mobile implements Comparable<Mobile> {

	String MobileName;
	String brand;
	String color;
	double price;

	@Override
	public String toString() {
		return "Comparabledemo1 [MobileName=" + MobileName + ", brand=" + brand + ", color=" + color + ", price="
				+ price + "]";
	}

	public Mobile(String mobileName, String brand, String color, double price) {
		super();
		MobileName = mobileName;
		this.brand = brand;
		this.color = color;
		this.price = price;
	}

	@Override 
	public int compareTo(Mobile o) {
		if(this.price < o.price) {
			return -1;
		}else if(this.price > o.price) {
			return 1;
		}else {
			return 0;
		}
		//or
		// return this.model.compareTo(o.model)
	}

}
