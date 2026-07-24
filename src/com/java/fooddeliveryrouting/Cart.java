package com.java.fooddeliveryrouting;

import java.util.ArrayList;

public class Cart {
	ArrayList<CartItem> cart = new ArrayList<>();

    public void addItem(MenuItem item,int qty){

        cart.add(new CartItem(item,qty));

        System.out.println("Added Successfully.");
    }

    public void displayBill(){

        int total=0;

        System.out.println("\nYOUR CART");

        for(CartItem c:cart){

            System.out.printf("%-20s x%d   ₹%d\n",
                    c.item.getName(),
                    c.quantity,
                    c.getTotal());

            total+=c.getTotal();
        }

        double gst=total*0.05;

        int delivery=40;

        double finalBill=total+gst+delivery;

        System.out.println("-------------------------");
        System.out.println("Subtotal : "+total);
        System.out.println("GST : "+gst);
        System.out.println("Delivery : "+delivery);
        System.out.println("-------------------------");
        System.out.println("TOTAL : "+finalBill);
    }
}
