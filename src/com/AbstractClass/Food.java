package com.AbstractClass;

public class Food {

	public static void main(String[] args) {

		FoodDelivery.appName();

		Swiggy s = new Swiggy("Paradise", "Hyderabad");

		System.out.println("\n--- SWIGGY ---");

		s.displayRestaurantDetails();
		s.prepareFood();
		s.foodType();
		s.placeOrder();
		s.makePayment();
		s.trackOrder();
		s.cancelOrder();

		Zomato z = new Zomato("Pizza Hut", "Secunderabad");

		System.out.println("\n--- ZOMATO ---");

		z.displayRestaurantDetails();
		z.prepareFood();
		z.foodType();
		z.placeOrder();
		z.makePayment();
		z.trackOrder();
		z.cancelOrder();

		System.out.println("\nTotal Restaurants: " + Restaurant.totalRestaurants);
	}

}
