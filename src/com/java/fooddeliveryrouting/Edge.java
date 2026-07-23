package com.java.fooddeliveryrouting;

public class Edge {
	 Location destination;
	    int distance;

	    public Edge(Location destination, int distance) {
	        this.destination = destination;
	        this.distance = distance;
	    }
}
