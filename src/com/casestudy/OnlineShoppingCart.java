package com.casestudy;

import java.util.ArrayList;

public class OnlineShoppingCart {
    public static void main(String[] args) {

        ArrayList<String> cart = new ArrayList<>();

        // Adding products
        cart.add("Mobile");
        cart.add("Laptop");
        cart.add("Mobile");
        cart.add("Shoes");

        // Display all items
        System.out.println("Cart Items: " + cart);

        // Calculate total items
        System.out.println("Total Items: " + cart.size());

        // Count occurrences of Mobile
        int count = 0;
        for (String item : cart) {
            if (item.equals("Mobile")) {
                count++;
            }
        }
        System.out.println("Number of Mobiles: " + count);

        // Remove one Mobile
        cart.remove("Mobile");
        System.out.println("After Removing One Mobile: " + cart);

        // Clear cart after checkout
        cart.clear();
        System.out.println("Cart After Checkout: " + cart);
    }
}
