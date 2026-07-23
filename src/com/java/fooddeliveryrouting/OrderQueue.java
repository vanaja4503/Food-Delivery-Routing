package com.java.fooddeliveryrouting;

import java.util.LinkedList;
import java.util.Queue;

public class OrderQueue {
	Queue<Order> orders = new LinkedList<>();

    public void addOrder(Order order) {
        orders.offer(order);
    }

    public Order processOrder() {
        return orders.poll();
    }

    public boolean isEmpty() {
        return orders.isEmpty();
    }
}
