package com.vehiclerental;

public class Vehicle {
	int id;
	String model;
	double priceperday;
	boolean isAvailable;
	
	Vehicle(int id,String model,double priceperday){
		this.id = id;
		this.model = model;
		this.priceperday = priceperday;
		this.isAvailable = true;
		
	}
	void display() {
		System.out.println(id + "  " + model + "  " + priceperday + "  Rs.  "  + isAvailable + " ");
	}

}
