package com.java.fooddeliveryrouting;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class Dijkstra {
	public void shortestPath(Graph graph, Location source) {

        // Store shortest distance from source
        Map<Location, Integer> distance = new HashMap<>();

        // Store previous location
        Map<Location, Location> previous = new HashMap<>();

        // Priority Queue
        PriorityQueue<Location> pq = new PriorityQueue<>(
                Comparator.comparingInt(distance::get));

        // Initialize distances
        for (Location location : graph.getGraph().keySet()) {
            distance.put(location, Integer.MAX_VALUE);
        }

        distance.put(source, 0);
        pq.add(source);

        while (!pq.isEmpty()) {

            Location current = pq.poll();

            List<Edge> edges = graph.getGraph().get(current);

            for (Edge edge : edges) {

                Location neighbour = edge.destination;

                int newDistance = distance.get(current) + edge.distance;

                if (newDistance < distance.get(neighbour)) {

                    distance.put(neighbour, newDistance);

                    previous.put(neighbour, current);

                    pq.add(neighbour);
                }
            }
        }

        // Print shortest distances
        System.out.println("\nShortest Distance From " + source.getName());

        for (Location location : distance.keySet()) {

            System.out.print(location.getName() + " : ");

            if (distance.get(location) == Integer.MAX_VALUE)
                System.out.println("Not Reachable");
            else
                System.out.println(distance.get(location) + " km");
        }

        // Print routes
        System.out.println("\nShortest Routes:");

        for (Location location : previous.keySet()) {

            System.out.print(source.getName());

            printRoute(previous, location);

            System.out.println();
        }
    }

    private void printRoute(Map<Location, Location> previous,
                            Location destination) {

        if (previous.get(destination) == null) {
            System.out.print(" -> " + destination.getName());
            return;
        }

        printRoute(previous, previous.get(destination));

        System.out.print(" -> " + destination.getName());
    }
}
