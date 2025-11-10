package com.example.inventory;

import com.example.inventory.model.PerishableProduct;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class PerishableProductTest {

    @Test
    void expiry_logic() {
        PerishableProduct milk = new PerishableProduct(1, "Milk", 20, 3, LocalDate.now().plusDays(2));
        assertFalse(milk.isExpired(LocalDate.now()));
        assertTrue(milk.isExpired(LocalDate.now().plusDays(3)));
    }
}
