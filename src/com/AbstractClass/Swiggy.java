package com.AbstractClass;

public class Swiggy extends Restaurant {

	Swiggy(String name, String location) {
        super(name, location);
    }

    @Override
    void prepareFood() {
        System.out.println("Preparing Biryani");
    }

    @Override
    void foodType() {
        System.out.println("Non-Veg");
    }

    // Override only selected methods
    @Override
    public void placeOrder() {
        System.out.println("Swiggy Order Placed");
    }

    @Override
    public void makePayment() {
        System.out.println("Swiggy Payment Completed");
    }

}
