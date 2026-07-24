package com.java.fooddeliveryrouting;

import java.util.Scanner;

public class RestaurantSelection {
	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== Food Delivery System =====");
        System.out.println("Choose a Restaurant:");
        System.out.println("1. KFC");
        System.out.println("2. Domino's");
        System.out.println("3. Pizza Hut");
        System.out.println("4. Burger King");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.println("You selected: KFC");
                break;
            case 2:
                System.out.println("You selected: Domino's");
                break;
            case 3:
                System.out.println("You selected: Pizza Hut");
                break;
            case 4:
                System.out.println("You selected: Burger King");
                break;
            default:
                System.out.println("Invalid choice!");
        }

        sc.close();
    }
}
