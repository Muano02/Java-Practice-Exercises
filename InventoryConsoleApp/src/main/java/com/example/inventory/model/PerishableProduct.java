package com.example.inventory.model;

import java.time.LocalDate;

/**
 * Child class for perishable items.
 */
public class PerishableProduct extends Product {
    private LocalDate expiryDate;

    public PerishableProduct(int id, String name, double unitPrice, int quantity, LocalDate expiryDate) {
        super(id, name, unitPrice, quantity);
        this.expiryDate = expiryDate;
    }

    public LocalDate getExpiryDate() { return expiryDate; }
    public void setExpiryDate(LocalDate expiryDate) { this.expiryDate = expiryDate; }

    public boolean isExpired(LocalDate today) {
        return expiryDate.isBefore(today) || expiryDate.isEqual(today);
    }

    @Override
    public String getCategory() { return "Perishable"; }
}
