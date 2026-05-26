package com.leydisystems.proyectoarchivos.clases;

public class Product {
    // Variables
    private String productType;
    private String productName;
    private double productPrice;
    private int productQuantity;

    // Constructor
    public Product(String productType,
                   String productName,
                   double productPrice,
                   int productQuantity) {

        this.productType = productType;
        this.productName = productName;
        this.productPrice = productPrice;
        this.productQuantity = productQuantity;
    }

    // Getters
    public String getProductType() {
        return productType;
    }

    public String getProductName() {
        return productName;
    }

    public double getProductPrice() {
        return productPrice;
    }

    public int getProductQuantity() {
        return productQuantity;
    }

    // Calculate total
    public double getTotal() {

        return productPrice * productQuantity;
    }

    // Save format
    public String saveFileFormat() {

        return productType + "," +
                productName + "," +
                productPrice + "," +
                productQuantity + "," +
                getTotal();
    }
}
