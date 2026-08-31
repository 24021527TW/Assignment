 package com.univen.products;

/*
 * COM1321 - Object Oriented Programming
 * Assignment 1 - Product Management System
 * 
 * Author: [Mavhuthu Wavhudi]
 * Student Number: [24021527]
 * Date: August 2026
 * 
 * Description: ProductItem class - stores product data.
 */

public class ProductItem {
    private String code;
    private String name;
    private String category;
    private String warranty;
    private double price;
    private int stock;
    private String supplier;

    public ProductItem(String code, String name, String category, String warranty,
                       double price, int stock, String supplier) {
        this.code = code;
        this.name = name;
        this.category = category;
        this.warranty = warranty;
        this.price = price;
        this.stock = stock;
        this.supplier = supplier;
    }

    // Getters
    public String getCode() { return code; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public String getWarranty() { return warranty; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }
    public String getSupplier() { return supplier; }

    // Setters
    public void setCode(String code) { this.code = code; }
    public void setName(String name) { this.name = name; }
    public void setCategory(String category) { this.category = category; }
    public void setWarranty(String warranty) { this.warranty = warranty; }
    public void setPrice(double price) { this.price = price; }
    public void setStock(int stock) { this.stock = stock; }
    public void setSupplier(String supplier) { this.supplier = supplier; }
}