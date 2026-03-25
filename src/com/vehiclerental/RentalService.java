package com.vehiclerental;
import java.util.*;
public class RentalService {


	    List<Vehicle> vehicles = new ArrayList<>();
	    List<Rental> rentals = new ArrayList<>();
	    
	    int rentalCounter = 1;

	    void addVehicle(Vehicle v) {

	        vehicles.add(v);

	    }

	    void showVehicles() {

	        for (Vehicle v : vehicles) {

	            v.display();

	        }

	    }

	    void rentVehicle(int vehicleid, Customer customer,int days) {

	        for (Vehicle v : vehicles) {

	            if (v.id == vehicleid && v.isAvailable) {

	                v.isAvailable = false;
	                
	                Rental r = new Rental(rentalCounter++, v, customer, days);
	                rentals.add(r);
	                System.out.println("Vehicle rented successfully");
	                r.display();
	                return;

	            }

	        }

	        System.out.println("Vehicle not available");

	    }

	    void returnVehicle(int vehicleid) {

	        for (Vehicle v : vehicles) {

	            if (v.id == vehicleid) {

	                v.isAvailable = true;
	                System.out.println("Vehicle returned");
	                return;

	            }

	        }

	    }
	    void showRentals() {
	    	for (Rental r : rentals) {
	    		r.display();
	    	}
	    }
	}
	


