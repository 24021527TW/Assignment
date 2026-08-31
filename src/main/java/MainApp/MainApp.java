 package com.univen.products;

import java.util.Scanner;

/*
 * COM1321 - Object Oriented Programming
 * Assignment 1 - Product Management System
 * 
 * Author: [Mvhuthu wavhudi]
 * Student Number: [24021527]
 * Date: August 2026
 * 
 * Description: MainApp - entry point, displays menu and handles user choices.
 */

public class MainApp {
    public static void main(String[] args) {
        ProductInventory manager = new ProductInventory();
        try (Scanner scan = new Scanner(System.in)) {
            System.out.println("BRIGHT FUTURE TECHNOLOGIES APPLICATION");
            System.out.print("Enter (1) to launch menu or any other key to exit: ");
            String start = scan.nextLine();
            
            if (!start.equals("1")) {
                System.out.println("Exiting application...");
                scan.close();
                return;
            }
            
            boolean running = true;
            while (running) {
                displayMenu();
                System.out.print("Please select one of the following menu items: ");
                String choice = scan.nextLine();
                
                switch (choice) {
                    case "1" -> manager.addProduct();      // matches ProductInventory method
                    case "2" -> manager.searchProduct();   // matches ProductInventory method
                    case "3" -> manager.updateProduct();   // matches ProductInventory method
                    case "4" -> manager.deleteProduct();   // matches ProductInventory method
                    case "5" -> manager.printReport();     // matches ProductInventory method
                    case "6" -> {
                        System.out.println("Exiting application...");
                        running = false;
                    }
                    default -> System.out.println("Invalid choice. Please try again.");
                }
            }
        }
    }

    private static void displayMenu() {
        System.out.println("\nPlease select one of the following menu items:");
        System.out.println("(1) Capture a new product.");
        System.out.println("(2) Search for a product.");
        System.out.println("(3) Update a product.");
        System.out.println("(4) Delete a product.");
        System.out.println("(5) Print report.");
        System.out.println("(6) Exit Application.");
    }
}