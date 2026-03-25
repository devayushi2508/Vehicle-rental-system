package com.vehiclerental;

class Rental {

    int rentalId;
    Vehicle vehicle;
    Customer customer;
    int days;
    double totalCost;

    Rental(int rentalId, Vehicle vehicle, Customer customer, int days) {

        this.rentalId = rentalId;
        this.vehicle = vehicle;
        this.customer = customer;
        this.days = days;
        this.totalCost = days * vehicle.priceperday;

    }

    void display() {

        System.out.println(
            "Rental ID: " + rentalId +
            " | Customer: " + customer.name +
            " | Vehicle: " + vehicle.model +
            " | Days: " + days +
            " | Total Cost: " + totalCost
        );
    }
}