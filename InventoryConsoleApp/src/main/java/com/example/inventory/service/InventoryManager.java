package com.example.inventory.service;

import com.example.inventory.model.Product;

import java.util.Arrays;

/**
 * Manages an array of Product objects without using collections.
 * Demonstrates array algorithms: add, delete (compaction), search, filter, sort.
 */
public class InventoryManager {
    private final Product[] items;
    private int size = 0;

    public InventoryManager(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("Capacity must be positive");
        this.items = new Product[capacity];
    }

    public boolean addProduct(Product p) {
        if (size >= items.length) return false;
        items[size++] = p;
        return true;
    }

    public Product findById(int id) {
        for (int i = 0; i < size; i++) {
            if (items[i].getId() == id) return items[i];
        }
        return null;
    }

    public boolean deleteById(int id) {
        for (int i = 0; i < size; i++) {
            if (items[i].getId() == id) {
                // shift left to compact
                for (int j = i; j < size - 1; j++) items[j] = items[j+1];
                items[size - 1] = null;
                size--;
                return true;
            }
        }
        return false;
    }

    public boolean changeQuantity(int id, int delta) {
        Product p = findById(id);
        if (p == null) return false;
        int newQty = p.getQuantity() + delta;
        if (newQty < 0) newQty = 0;
        p.setQuantity(newQty);
        return true;
    }

    public Product[] getAll() {
        return Arrays.copyOf(items, size);
    }

    public Product[] searchByName(String term) {
        String q = term.toLowerCase();
        // First pass: count matches
        int count = 0;
        for (int i = 0; i < size; i++) {
            if (items[i].getName().toLowerCase().contains(q)) count++;
        }
        Product[] result = new Product[count];
        int idx = 0;
        for (int i = 0; i < size; i++) {
            if (items[i].getName().toLowerCase().contains(q)) result[idx++] = items[i];
        }
        return result;
    }

    public double totalInventoryValue() {
        double sum = 0.0;
        for (int i = 0; i < size; i++) sum += items[i].inventoryValue();
        return sum;
    }

    public void sortByNameAsc() {
        // Simple selection sort to avoid java.util.* sorting
        for (int i = 0; i < size - 1; i++) {
            int min = i;
            for (int j = i + 1; j < size; j++) {
                if (items[j].getName().compareToIgnoreCase(items[min].getName()) < 0) {
                    min = j;
                }
            }
            if (min != i) {
                Product tmp = items[i];
                items[i] = items[min];
                items[min] = tmp;
            }
        }
    }
}
