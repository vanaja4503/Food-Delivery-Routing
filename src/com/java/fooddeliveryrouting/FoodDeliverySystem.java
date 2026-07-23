package com.java.fooddeliveryrouting;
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

        // Create Locations
        Location restaurant = new Location("Restaurant");
        Location junction = new Location("Junction");
        Location customer = new Location("Customer");

        // Add Locations to Graph
        graph.addLocation(restaurant);
        graph.addLocation(junction);
        graph.addLocation(customer);

        // Add Roads
        graph.addRoad(restaurant, junction, 5);
        graph.addRoad(junction, customer, 3);
        graph.addRoad(restaurant, customer, 10);

        // Customer Places Order
        Order order = new Order("Vanaja", "Bindu");

        System.out.println("================================");
        System.out.println("      FOOD DELIVERY SYSTEM");
        System.out.println("================================");

        System.out.println("\nCustomer : " + order.customer);
        System.out.println("Restaurant : " + order.restaurant);

        // Add Order to Queue
        orderQueue.addOrder(order);

        System.out.println("\nOrder added to Queue.");

        // Process Order
     /*   Order currentOrder = orderQueue.processOrder();  */

        System.out.println("\nProcessing Order...");
        System.out.println("Order Accepted.");

        // Assign Delivery Partner
        System.out.println("\nDelivery Partner Assigned : " + partner.name);

        // Find Shortest Route
        System.out.println("\nFinding Shortest Route...\n");

        Dijkstra dijkstra = new Dijkstra();
        dijkstra.shortestPath(graph, restaurant);

        // Delivery Completed
        System.out.println("\nOrder Delivered Successfully.");
}
}


