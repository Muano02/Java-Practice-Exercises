package com.example.inventory;

import com.example.inventory.model.NonPerishableProduct;
import com.example.inventory.service.InventoryManager;
import com.example.inventory.util.ReportPrinter;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ReportPrinterTest {

    @Test
    void report_has_borders_and_total() {
        InventoryManager m = new InventoryManager(3);
        m.addProduct(new NonPerishableProduct(1, "USB-C Cable", 100, 2, 24));
        String report = ReportPrinter.buildInventoryReport(m);

        String[] lines = report.split("\n");
        assertTrue(lines[0].startsWith("**")); // star border
        assertTrue(report.contains("INVENTORY REPORT"));
        assertTrue(report.contains("TOTAL INVENTORY VALUE"));
    }
}
