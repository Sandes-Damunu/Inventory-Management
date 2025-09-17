package com.inventory.main;

import com.inventory.model.Product;

public class TestProduct {

    public static void main(String[] args) {
        System.out.println("Testing Product class");

        //crete object
        Product mobile = new Product (1, "iphone 15", "Mobile Phones", 800.00, 4, 5, "Apple" );
        System.out.println("created " + mobile);

        //low stock
        System.out.println("Is stock low? " + mobile.isLowStock());

        //add stock
        mobile.addStock(5);
        System.out.println("Adding 5 to stock: " + mobile.getStockQuantity());

        //remove stock
        boolean removed = mobile.removeStock(5);
        System.out.println("Removing 5 items from stock: " + removed);
        System.out.println("updated stock: " + mobile);
        System.out.println("Is stock low? " + mobile.isLowStock());
        
    }

}
