package com.AbstractClass;

public interface FoodDelivery {
	
	public abstract void placeOrder();
	
	public abstract void cancelOrder();
	
	public abstract void trackOrder();
	
	public abstract void makePayment();
	
	default void deliveryInstructions() {
		System.out.println(" Follow Delivary Instrction");
	}
	
	 default void customerSupport() {
	        System.out.println("Customer support available");
	    }

	
	static void appName() {
		System.out.println("Food Delivary app");
	}
	
	
	
	
	

}
