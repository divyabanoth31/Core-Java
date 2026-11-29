package com.polymorphism;

public class Area {
	
	
	public void calculateArea(int side) {
		System.out.println("Area if the sqaure is:"+  (side * side));
	}
	
	public void calculateArea(int length, int breadth) {
		System.out.println("Area of Rectangle is : " + (length * breadth));
	}
	
	public void calculateArea(double radius) {
		System.out.println("Area of Circle is :"+ (3.14 * radius * radius));
		
	}

	public static void main(String[] args) {
		Area a = new Area();
		
		a.calculateArea(5);
		a.calculateArea(20, 40);
		a.calculateArea(7.0);
		

	}

}
