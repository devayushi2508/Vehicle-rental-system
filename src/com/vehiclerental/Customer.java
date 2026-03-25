package com.vehiclerental;

public class Customer {
	int Customerid;
	String name;
	
	Customer(int Customerid,String name){
		this.Customerid = Customerid;
		this.name = name;
		
		
	}
	void display() {
		System.out.println(Customerid + "  " + name + "   ");
	}
	
	

}
