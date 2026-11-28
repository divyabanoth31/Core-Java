package com.AbstractClass;

public class Zomato extends Restaurant {

	Zomato(String name, String location) {
		super(name, location);
	}

	@Override
	void prepareFood() {
		System.out.println("Preparing Pizza");
	}

	@Override
	void foodType() {
		System.out.println("Veg");
	}

	// Override only selected methods
	@Override
	public void trackOrder() {
		System.out.println("Zomato Tracking Order");
	}

	@Override
	public void cancelOrder() {
		System.out.println("Zomato Order Cancelled");
	}

}
