 package com.univen.products;

/*
 * COM1321 - Object Oriented Programming
 * Assignment 1 - Product Management System
 * 
 * Author: [Mavhuthu Wavhudi]
 * Student Number: [24021527]
 * Date: August 2026
 * 
 * Description: ReportGenerator - provides getters/setters for report data.
 */

public class ReportGenerator {
    private String code;
    private String name;
    private String category;
    private String warranty;
    private double price;
    private int stock;
    private String supplier;

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getWarranty() { return warranty; }
    public void setWarranty(String warranty) { this.warranty = warranty; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    public String getSupplier() { return supplier; }
    public void setSupplier(String supplier) { this.supplier = supplier; }
}