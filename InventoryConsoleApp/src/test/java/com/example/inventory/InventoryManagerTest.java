package com.example.inventory;

import com.example.inventory.model.NonPerishableProduct;
import com.example.inventory.model.PerishableProduct;
import com.example.inventory.model.Product;
import com.example.inventory.service.InventoryManager;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class InventoryManagerTest {

    @Test
    void add_find_update_delete_flow() {
        InventoryManager m = new InventoryManager(5);
        Product a = new PerishableProduct(1, "Yogurt", 15.0, 10, LocalDate.now().plusDays(7));
        Product b = new NonPerishableProduct(2, "Kettle", 299.0, 5, 12);
        assertTrue(m.addProduct(a));
        assertTrue(m.addProduct(b));

        assertEquals("Yogurt", m.findById(1).getName());
        assertTrue(m.changeQuantity(1, -3));
        assertEquals(7, m.findById(1).getQuantity());

        assertTrue(m.deleteById(2));
        assertNull(m.findById(2));
    }

    @Test
    void search_and_sort_and_total() {
        InventoryManager m = new InventoryManager(10);
        m.addProduct(new NonPerishableProduct(10, "Cable", 50, 3, 24));
        m.addProduct(new NonPerishableProduct(11, "Camera", 5000, 1, 12));
        m.addProduct(new NonPerishableProduct(12, "Case", 150, 2, 6));

        assertEquals(3, m.searchByName("ca").length); // Cable, Camera, Case

        m.sortByNameAsc();
        Product[] all = m.getAll();
        assertEquals("Cable", all[0].getName());
        assertEquals("Camera", all[1].getName());
        assertEquals("Case", all[2].getName());

        assertEquals(50*3 + 5000*1 + 150*2, m.totalInventoryValue(), 0.0001);
    }
}
