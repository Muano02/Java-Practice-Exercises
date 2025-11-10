package com.example.inventory.model;

/**
 * Child class for non-perishable items.
 */
public class NonPerishableProduct extends Product {
    private int warrantyMonths;

    public NonPerishableProduct(int id, String name, double unitPrice, int quantity, int warrantyMonths) {
        super(id, name, unitPrice, quantity);
        this.warrantyMonths = warrantyMonths;
    }

    public int getWarrantyMonths() { return warrantyMonths; }
    public void setWarrantyMonths(int warrantyMonths) { this.warrantyMonths = warrantyMonths; }

    @Override
    public String getCategory() { return "Non-Perishable"; }
}
