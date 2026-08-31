 package com.univen.products;

import java.util.Scanner;

/*
 * COM1321 - Object Oriented Programming
 * Assignment 1 - Product Management System
 * 
 * Author: [Mavhuthu Wavhudi]
 * Student Number: [24021527]
 * Date: August 2026
 * 
 * Description: ProductInventory - manages products using an array.
 *              Contains all business logic: add, search, update, delete, report.
 */

public class ProductInventory {
    private final ProductItem[] inventory;
    private int productCount;
    private final Scanner input;
    private static final int MAX_PRODUCTS = 100;

    public ProductInventory() {
        inventory = new ProductItem[MAX_PRODUCTS];
        productCount = 0;
        input = new Scanner(System.in);
    }

    // ----- ADD PRODUCT -----
    public void addProduct() {
        System.out.println("\n--- CAPTURE A NEW PRODUCT ---");

        System.out.print("Enter product code: ");
        String code = input.nextLine();

        if (findProduct(code) != null) {
            System.out.println("Product code already exists!");
            returnToMenu();
            return;
        }

        System.out.print("Enter product name: ");
        String name = input.nextLine();

        int categoryChoice = getValidCategory();
        String category = convertCategory(categoryChoice);

        System.out.print("Enter (1) for 6 months or any other key for 2 years: ");
        String warrantyInput = input.nextLine();
        String warranty = warrantyInput.equals("1") ? "6 months" : "2 years";

        System.out.print("Enter price for " + name + " >> ");
        double price = Double.parseDouble(input.nextLine());

        System.out.print("Enter stock level for " + name + " >> ");
        int stock = Integer.parseInt(input.nextLine());

        System.out.print("Enter supplier for " + name + " >> ");
        String supplier = input.nextLine();

        ProductItem newProduct = new ProductItem(code, name, category, warranty, price, stock, supplier);
        inventory[productCount] = newProduct;
        productCount++;

        System.out.println("Product saved successfully!!!");
        returnToMenu();
    }

    // ----- SEARCH PRODUCT -----
    public void searchProduct() {
        System.out.print("\nEnter product code to search: ");
        String code = input.nextLine();

        ProductItem found = findProduct(code);

        if (found != null) {
            System.out.println("\n--- PRODUCT SEARCH RESULTS ---");
            System.out.println("PRODUCT CODE: " + found.getCode());
            System.out.println("PRODUCT NAME: " + found.getName());
            System.out.println("PRODUCT CATEGORY: " + found.getCategory());
            System.out.println("PRODUCT WARRANTY: " + found.getWarranty());
            System.out.println("PRODUCT PRICE: R " + found.getPrice());
            System.out.println("PRODUCT STOCK: " + found.getStock());
            System.out.println("PRODUCT SUPPLIER: " + found.getSupplier());
        } else {
            System.out.println("\nThe product cannot be located. Invalid Product");
        }

        returnToMenu();
    }

    // ----- UPDATE PRODUCT -----
    public void updateProduct() {
        System.out.print("\nEnter product code to update: ");
        String code = input.nextLine();

        ProductItem product = findProduct(code);

        if (product == null) {
            System.out.println("Product not found!");
            returnToMenu();
            return;
        }

        System.out.println("Update warranty? (y/n): ");
        if (input.nextLine().equalsIgnoreCase("y")) {
            System.out.print("Enter new warranty (1 for 6 months, any other for 2 years): ");
            String w = input.nextLine();
            product.setWarranty(w.equals("1") ? "6 months" : "2 years");
        }

        System.out.println("Update price? (y/n): ");
        if (input.nextLine().equalsIgnoreCase("y")) {
            System.out.print("Enter new price: ");
            double newPrice = Double.parseDouble(input.nextLine());
            product.setPrice(newPrice);
        }

        System.out.println("Update stock level? (y/n): ");
        if (input.nextLine().equalsIgnoreCase("y")) {
            System.out.print("Enter new stock level: ");
            int newStock = Integer.parseInt(input.nextLine());
            product.setStock(newStock);
        }

        System.out.println("Product details has been updated successfully!!!");
        returnToMenu();
    }

    // ----- DELETE PRODUCT -----
    public void deleteProduct() {
        System.out.print("\nEnter product code to delete: ");
        String code = input.nextLine();

        int index = findIndex(code);

        if (index == -1) {
            System.out.println("Product not found!");
            returnToMenu();
            return;
        }

        System.out.print("Confirm delete? (y/n): ");
        if (input.nextLine().equalsIgnoreCase("y")) {
            // Shift array left
            for (int i = index; i < productCount - 1; i++) {
                inventory[i] = inventory[i + 1];
            }
            inventory[productCount - 1] = null;
            productCount--;
            System.out.println("Product deleted successfully!");
        } else {
            System.out.println("Deletion cancelled.");
        }

        returnToMenu();
    }

    // ----- PRINT REPORT -----
    public void printReport() {
        System.out.println("\n--- PRODUCT REPORT ---");

        if (productCount == 0) {
            System.out.println("No products available.");
            returnToMenu();
            return;
        }

        double totalValue = 0;
        for (int i = 0; i < productCount; i++) {
            ProductItem p = inventory[i];
            System.out.println("PRODUCT " + (i + 1));
            System.out.println("PRODUCT CODE >" + p.getCode());
            System.out.println("PRODUCT NAME >" + p.getName());
            System.out.println("PRODUCT CATEGORY >" + p.getCategory());
            System.out.println("PRODUCT WARRANTY >" + p.getWarranty());
            System.out.println("PRODUCT PRICE >" + p.getPrice());
            System.out.println("PRODUCT LEVEL >" + p.getStock());
            System.out.println("PRODUCT SUPPLIER >" + p.getSupplier());
            System.out.println();
            totalValue += p.getPrice();
        }

        System.out.println("TOTAL PRODUCT COUNT: " + productCount);
        System.out.println("TOTAL PRODUCT VALUE: R " + totalValue);
        if (productCount > 0) {
            double avg = totalValue / productCount;
            System.out.println("AVERAGE PRODUCT VALUE: R " + avg);
        }

        returnToMenu();
    }

    // ----- HELPER METHODS -----
    private ProductItem findProduct(String code) {
        for (int i = 0; i < productCount; i++) {
            if (inventory[i].getCode().equalsIgnoreCase(code)) {
                return inventory[i];
            }
        }
        return null;
    }

    private int findIndex(String code) {
        for (int i = 0; i < productCount; i++) {
            if (inventory[i].getCode().equalsIgnoreCase(code)) {
                return i;
            }
        }
        return -1;
    }

    private int getValidCategory() {
        int choice = -1;
        boolean valid = false;
        while (!valid) {
            System.out.println("Select product category:");
            System.out.println("Desktop Computer - 1");
            System.out.println("Laptop - 2");
            System.out.println("Tablet - 3");
            System.out.println("Printer - 4");
            System.out.println("Gaming Console - 5");
            System.out.print("Product Category >> ");
            try {
                choice = Integer.parseInt(input.nextLine());
                if (choice >= 1 && choice <= 5) {
                    valid = true;
                } else {
                    System.out.println("Invalid category! Enter 1-5.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter a number.");
            }
        }
        return choice;
    }

    private String convertCategory(int choice) {
        return switch (choice) {
            case 1 -> "Desktop Computer";
            case 2 -> "Laptop";
            case 3 -> "Tablet";
            case 4 -> "Printer";
            case 5 -> "Gaming Console";
            default -> "Unknown";
        };
    }

    private void returnToMenu() {
        System.out.print("\nEnter (1) to launch menu or any other key to exit: ");
        String choice = input.nextLine();
        if (!choice.equals("1")) {
            System.out.println("Exiting application...");
            System.exit(0);
        }
    }
}