package main.java;

import java.util.*;

public class IceCreamRecommendation {

    // HashMap to store permitted flavours with age range preferences
    private HashMap<String, String> permittedFlavours;

    // HashMap to store sales data
    private HashMap<String, Integer> salesData;

    public IceCreamRecommendation() {
        // Initialize permitted flavours with age range preferences
        permittedFlavours = new HashMap<>();
        permittedFlavours.put("1-20", "Chocolate");
        permittedFlavours.put("21-30", "Vanilla");
        permittedFlavours.put("31-50", "Strawberry");
        permittedFlavours.put("51-60", "Mint");
        permittedFlavours.put("60+", "Coffee");

        // Initialize sales data collection
        salesData = new HashMap<>();
    }

    /**
     * Adds a sale entry for a specific flavour
     * @param flavour The ice cream flavour
     * @param quantity Number of items sold
     * @return boolean indicating if the sale was added successfully
     */
    public boolean addSale(String flavour, int quantity) {
        // Check if flavour is permitted
        if (!isPermittedFlavour(flavour)) {
            return false;
        }

        // Update or add sales data
        salesData.merge(flavour, quantity, Integer::sum);
        return true;
    }

    /**
     * Gets the top three selling flavours
     * @return Array of top three flavours
     */
    public String[] getTopThreeFlavours() {
        // Sort sales data by value in descending order
        List<Map.Entry<String, Integer>> sortedSales = new ArrayList<>(salesData.entrySet());
        sortedSales.sort((e1, e2) -> e2.getValue().compareTo(e1.getValue()));

        // Get top three (or less if not enough data)
        int size = Math.min(3, sortedSales.size());
        String[] topFlavours = new String[size];

        for (int i = 0; i < size; i++) {
            topFlavours[i] = sortedSales.get(i).getKey();
        }

        return topFlavours;
    }

    /**
     * Recommends a flavour based on age
     * @param age Customer's age
     * @return Recommended flavour based on age range
     */
    public String recommendFlavourByAge(int age) {
        if (age <= 0) {
            return "Invalid Age";
        }

        if (age <= 20) return permittedFlavours.get("1-20");
        if (age <= 30) return permittedFlavours.get("21-30");
        if (age <= 50) return permittedFlavours.get("31-50");
        if (age <= 60) return permittedFlavours.get("51-60");
        return permittedFlavours.get("60+");
    }

    /**
     * Lists all sales data
     */
    public void listAllSales() {
        if (salesData.isEmpty()) {
            System.out.println("No sales data available");
            return;
        }

        System.out.println("Current Sales Data:");
        salesData.entrySet()
                .stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .forEach(entry -> System.out.printf("%s: %d units%n",
                        entry.getKey(), entry.getValue()));
    }

    /**
     * Helper method to check if a flavour is permitted
     * @param flavour The flavour to check
     * @return boolean indicating if the flavour is permitted
     */
    private boolean isPermittedFlavour(String flavour) {
        return permittedFlavours.containsValue(flavour);
    }
}
