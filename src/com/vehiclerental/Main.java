package com.vehiclerental;

import java.util.*;
public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        RentalService service = new RentalService();

        service.addVehicle(new Car(1,"Swift",2000));
        service.addVehicle(new Car(2,"Thar",4000));
        service.addVehicle(new Car(3,"Creta",3500));

        while(true){

            System.out.println("\n1 View Vehicles");
            System.out.println("2 Rent Vehicle");
            System.out.println("3 Return Vehicle");
            System.out.println("4 Exit");

            int choice = sc.nextInt();

            switch(choice){

                case 1:
                    service.showVehicles();
                    break;

                case 2:
                    
                    
                    System.out.println("Enter Customer ID");
                    int cid = sc.nextInt();
                    sc.nextLine();
                    
                    System.out.println("Enter a customer name:");
                    String name = sc.nextLine();
                    
                    Customer c = new Customer(cid, name);
                    
                    System.out.println("Enter Vehicle ID:");
                    int vid = sc.nextInt();
                    
                    System.out.println("Enter number of days:");
                    int days = sc.nextInt();
                    
                    service.rentVehicle(vid,c,days);
                    break;
                    

                case 3:
                    System.out.println("Enter vehicle id:");
                    int returnId = sc.nextInt();
                    service.returnVehicle(returnId);
                    break;

                case 4:
                    System.exit(0);

            }
        }
    }
}


