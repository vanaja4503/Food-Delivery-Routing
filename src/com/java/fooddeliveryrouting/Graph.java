package com.java.fooddeliveryrouting;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Graph {

	    private Map<Location, List<Edge>> map = new HashMap<>();

	    public void addLocation(Location location) {
	        map.putIfAbsent(location, new ArrayList<>());
	    }

	    public void addRoad(Location from, Location to, int distance) {
	        map.get(from).add(new Edge(to, distance));
	        map.get(to).add(new Edge(from, distance));
	    }

	    public Map<Location, List<Edge>> getGraph() {
	        return map;
	    }
}
