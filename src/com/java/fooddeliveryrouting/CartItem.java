package com.java.fooddeliveryrouting;

public class CartItem {
	MenuItem item;
    int quantity;

    public CartItem(MenuItem item, int quantity) {
        this.item = item;
        this.quantity = quantity;
    }

    public int getTotal() {
        return item.getPrice() * quantity;
    }
}
