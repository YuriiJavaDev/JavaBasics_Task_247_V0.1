package com.yurii.pavlenko;

/**
 * Representing a product with a fixed identity.
 */
public class Product {
    private int productID;
    private String productName;

    /**
     * The only way to set product data is through this constructor.
     */
    public Product(int id, String name) {
        this.productID = id;
        this.productName = name;
    }

    // Only Getters are provided to ensure the object is read-only after creation

    public int getProductID() {
        return productID;
    }

    public String getProductName() {
        return productName;
    }
}