package com.java.fooddeliveryrouting;

import java.util.Scanner;

public class FoodDeliverySystem {

    private Graph graph;
    private OrderQueue orderQueue;
    private DeliveryPartner partner;

    public FoodDeliverySystem() {

        graph = new Graph();
        orderQueue = new OrderQueue();
        partner = new DeliveryPartner("Vishnavi");
    }

    public void start() {

        Scanner sc = new Scanner(System.in);

        System.out.println("====================================================");
        System.out.println("          FOOD DELIVERY ROUTING SYSTEM");
        System.out.println("====================================================");

        // Customer Details
        System.out.print("\nEnter Customer Name : ");
        String customerName = sc.nextLine();

        System.out.println("\nWelcome " + customerName + "!");

        // Restaurant Selection
        System.out.println("\nAvailable Restaurants");
        System.out.println("1. KFC");
        System.out.println("2. Domino's");
        System.out.println("3. Pizza Hut");
        System.out.println("4. Burger King");

        System.out.print("\nEnter Choice : ");
        int choice = sc.nextInt();

        String restaurantName = "";

        switch (choice) {
        case 1:
            restaurantName = "KFC";
            break;

        case 2:
            restaurantName = "Domino's";
            break;

        case 3:
            restaurantName = "Pizza Hut";
            break;

        case 4:
            restaurantName = "Burger King";
            break;

        default:
            restaurantName = "Restaurant";
        }

        System.out.println("\nRestaurant Selected : " + restaurantName);

        // Menu
        System.out.println("\n------------------------------------");
        System.out.println("MENU");
        System.out.println("------------------------------------");
        System.out.println("1. Veg Pizza          ₹199");
        System.out.println("2. Chicken Pizza      ₹299");
        System.out.println("3. Garlic Bread       ₹129");
        System.out.println("4. Coke               ₹49");
        System.out.println("5. French Fries       ₹99");
        System.out.println("6. Chocolate Lava     ₹109");

        int total = 0;
        char more;

        do {

            System.out.print("\nEnter Item : ");
            int item = sc.nextInt();

            System.out.print("Quantity : ");
            int qty = sc.nextInt();

            int price = 0;
            String itemName = "";

            switch (item) {

            case 1:
                itemName = "Veg Pizza";
                price = 199;
                break;

            case 2:
                itemName = "Chicken Pizza";
                price = 299;
                break;

            case 3:
                itemName = "Garlic Bread";
                price = 129;
                break;

            case 4:
                itemName = "Coke";
                price = 49;
                break;

            case 5:
                itemName = "French Fries";
                price = 99;
                break;

            case 6:
                itemName = "Chocolate Lava";
                price = 109;
                break;
            }

            int bill = price * qty;

            total += bill;

            System.out.println("Added Successfully.");

            System.out.print("Do you want another item (Y/N)? ");
            more = sc.next().charAt(0);

        } while (more == 'Y' || more == 'y');

        // Bill
        System.out.println("\n==============================");
        System.out.println("YOUR BILL");
        System.out.println("==============================");

        double gst = total * 0.05;
        int delivery = 40;
        double finalBill = total + gst + delivery;

        System.out.println("Subtotal           : ₹" + total);
        System.out.println("GST (5%)           : ₹" + gst);
        System.out.println("Delivery Charge    : ₹" + delivery);

        System.out.println("------------------------------");
        System.out.println("TOTAL BILL         : ₹" + finalBill);
        System.out.println("------------------------------");

        // Payment
        System.out.println("\nChoose Payment");
        System.out.println("1. Cash On Delivery");
        System.out.println("2. UPI");
        System.out.println("3. Credit Card");

        System.out.print("Enter Choice : ");
        int pay = sc.nextInt();

        System.out.println("\nProcessing Payment...");

        switch (pay) {

        case 1:
            System.out.println("Cash On Delivery Selected.");
            break;

        case 2:
            System.out.println("UPI Payment Successful.");
            break;

        case 3:
            System.out.println("Credit Card Payment Successful.");
            break;

        default:
            System.out.println("Invalid Payment Option.");
        }

        // Graph
        Location restaurant = new Location(restaurantName);
        Location junction = new Location("Junction");
        Location customer = new Location(customerName);

        graph.addLocation(restaurant);
        graph.addLocation(junction);
        graph.addLocation(customer);

        graph.addRoad(restaurant, junction, 5);
        graph.addRoad(junction, customer, 3);
        graph.addRoad(restaurant, customer, 10);

        Order order = new Order(customerName, restaurantName);

        orderQueue.addOrder(order);

        System.out.println("\n======================================");
        System.out.println("ORDER STATUS");
        System.out.println("======================================");

        System.out.println("\nOrder Added To Queue");

        System.out.println("\nPreparing Food...");

        System.out.println("Food Ready.");

        System.out.println("\nDelivery Partner Assigned");

        System.out.println("Name : " + partner.name);

        System.out.println("\nFinding Shortest Route...\n");

        Dijkstra dijkstra = new Dijkstra();

        dijkstra.shortestPath(graph, restaurant);

        System.out.println("\nEstimated Time : 18 Minutes");

        System.out.println("\nOrder Out For Delivery...");

        System.out.println("\nOrder Delivered Successfully.");

        System.out.println("\n★★★★★★★★★★★★★★★★★★★★★★★★★★");

        System.out.println("\nThank You " + customerName);

        System.out.println("\nPlease Visit Again!");

        System.out.println("\n★★★★★★★★★★★★★★★★★★★★★★★★★★");
    }
}