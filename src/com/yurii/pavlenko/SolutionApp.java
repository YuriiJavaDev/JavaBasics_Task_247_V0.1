package com.yurii.pavlenko;

/**
 * Demonstrating the read-only nature of the Product class.
 */
public class SolutionApp {

    public static void main(String[] args) {
        // Create a product. Its data is now "etched in stone".
        Product product = new Product(101, "Milk");

        // Retrieve data using getters
        System.out.println("id: " + product.getProductID());
        System.out.println("name: " + product.getProductName());

        /* Attempting to change data.
         * These lines are commented out because they will cause compilation errors.
         * No setters + private fields = total protection.
         */

        // product.productID = 202;         // Error: private access
        // product.productName = "Kefir";   // Error: private access
        // product.setProductID(202);       // Error: method does not exist
    }
}