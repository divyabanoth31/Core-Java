package com.AbstractClass;

public  abstract class  Restaurant implements FoodDelivery {

	String restaurantName;
    String location;

    static int totalRestaurants = 0;

    Restaurant(String restaurantName, String location) {
        this.restaurantName = restaurantName;
        this.location = location;
        totalRestaurants++;
    }

    // Dummy implementations
    public void placeOrder() {
        System.out.println("Order functionality");
    }

    public void cancelOrder() {
        System.out.println("Cancel functionality");
    }

    public void trackOrder() {
        System.out.println("Tracking functionality");
    }

    public void makePayment() {
        System.out.println("Payment functionality");
    }

    // Abstract methods
    abstract void prepareFood();

    abstract void foodType();

    // Concrete methods
    void displayRestaurantDetails() {
        System.out.println("Restaurant: " + restaurantName);
        System.out.println("Location: " + location);
    }
	
	
}
