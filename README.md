# Warehouse Inventory: Immutable Identity (JavaBasics_Task_247_V0.1)

## 📖 Description
In data-sensitive systems, some attributes must remain constant throughout an object's life. This project demonstrates the creation of **Read-Only Objects**. By combining `private` fields with a parameterized constructor and providing only **Getters**, we create a "locked" entity. Once a `Product` is instantiated, its `productID` and `productName` are set forever, mimicking a physical non-erasable tag on a warehouse item.

## 📋 Requirements Compliance
- **Read-Only Encapsulation**: Implemented private fields without corresponding setters.
- **Constructor Injection**: All data is provided at the moment of object creation.
- **Access Control**: Verified that external modification is impossible via compilation errors.
- **Naming Conventions**: Followed PascalCase for the `Product` class and camelCase for members.

## 🚀 Architectural Stack
- Java 8+ (Encapsulation, Immutability concepts, Access Modifiers)

## 🏗️ Implementation Details
- **Product**: The Model. Acts as a secure data container with no modification API.
- **SolutionApp**: The Entry Point. Demonstrates data retrieval and the impossibility of state mutation.

## 📋 Expected result
The code will only compile if lines attempting direct modification are commented out:
```text
id: 101
name: Milk
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_247/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                  ├── Product.java        (Read-Only Model)
    │                  └── SolutionApp.java    (Entry Point)
    └── README.md

Code
```java
package com.yurii.pavlenko;

public class SolutionApp {

    public static void main(String[] args) {

        Product product = new Product(101, "Milk");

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
```
```java
package com.yurii.pavlenko;

public class Product {
    private int productID;
    private String productName;

    public Product(int id, String name) {
        this.productID = id;
        this.productName = name;
    }

    public int getProductID() {
        return productID;
    }

    public String getProductName() {
        return productName;
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
