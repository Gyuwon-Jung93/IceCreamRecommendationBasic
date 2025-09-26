package main.java;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        // Initialize an object of the class IceCreamRecommendation
        IceCreamRecommendation iceCreamRecommendation = new IceCreamRecommendation();

        while (choice != 5) {
            // Display menu
            System.out.println("\n=== Ice Cream Recommendation System ===");
            System.out.println("1. List all sales");
            System.out.println("2. Add new sale");
            System.out.println("3. View top three flavours");
            System.out.println("4. Get age-based recommendation");
            System.out.println("5. Exit");
            System.out.print("\nEnter your choice (1-5): ");

            // Input validation for menu choice
            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // Clear buffer

                switch (choice) {
                    case 1:
                        System.out.println("\n=== Current Sales Report ===");
                        iceCreamRecommendation.listAllSales();
                        break;

                    case 2:
                        System.out.println("\n=== Add New Sale ===");
                        System.out.println("Available flavours: Vanilla, Strawberry, Chocolate, Mint, Coffee");
                        System.out.print("Enter flavour: ");
                        String flavour = scanner.nextLine();

                        System.out.print("Enter quantity sold: ");
                        int quantity = scanner.nextInt();
                        scanner.nextLine(); // Clear buffer

                        if (iceCreamRecommendation.addSale(flavour, quantity)) {
                            System.out.println("Sale added successfully!");
                        } else {
                            System.out.println("Invalid flavour! Please enter a valid flavour.");
                        }
                        break;

                    case 3:
                        System.out.println("\n=== Top Three Flavours ===");
                        String[] topFlavours = iceCreamRecommendation.getTopThreeFlavours();
                        if (topFlavours.length == 0) {
                            System.out.println("No sales data available yet.");
                        } else {
                            for (int i = 0; i < topFlavours.length; i++) {
                                System.out.println((i + 1) + ". " + topFlavours[i]);
                            }
                        }
                        break;

                    case 4:
                        System.out.println("\n=== Age-based Recommendation ===");
                        System.out.print("Enter customer's age: ");
                        int age = scanner.nextInt();
                        scanner.nextLine(); // Clear buffer

                        String recommendation = iceCreamRecommendation.recommendFlavourByAge(age);
                        System.out.println("Recommended flavour: " + recommendation);
                        break;

                    case 5:
                        System.out.println("\nThank you for using Ice Cream Recommendation System!");
                        System.exit(0);
                        break;

                    default:
                        System.out.println("\nInvalid choice! Please enter a number between 1 and 5.");
                        break;
                }
            } catch (Exception e) {
                System.out.println("\nInvalid input! Please enter a valid number.");
                scanner.nextLine(); // Clear buffer
                choice = 0; // Reset choice to continue loop
            }
        }

        scanner.close();
    }
}
