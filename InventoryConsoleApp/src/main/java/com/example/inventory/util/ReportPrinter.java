package com.example.inventory.util;

import com.example.inventory.model.NonPerishableProduct;
import com.example.inventory.model.PerishableProduct;
import com.example.inventory.model.Product;
import com.example.inventory.service.InventoryManager;

import java.time.LocalDate;

/**
 * Builds a neat console report inside a star box, aligned and not centered.
 */
public class ReportPrinter {

    public static String buildInventoryReport(InventoryManager manager) {
        Product[] all = manager.getAll();
        int width = 80;
        StringBuilder sb = new StringBuilder();

        String border = "*".repeat(width);
        sb.append(border).append("\n");
        sb.append(padl("INVENTORY REPORT", width)).append("\n");
        sb.append(padl("Generated: " + LocalDate.now(), width)).append("\n");
        sb.append(border).append("\n");

        String header = String.format("%-6s %-26s %8s %8s %-14s %-18s",
                "ID", "Name", "Price", "Qty", "Type", "Extra");
        sb.append(padl(header, width)).append("\n");
        sb.append(padl("-".repeat(header.length()), width)).append("\n");

        if (all.length == 0) {
            sb.append(padl("No products available.", width)).append("\n");
        } else {
            for (Product p : all) {
                String type = (p instanceof PerishableProduct) ? "Perishable" : "Non-Perishable";
                String extra = (p instanceof PerishableProduct per)
                        ? "Exp:" + per.getExpiryDate()
                        : "Warranty:" + ((NonPerishableProduct) p).getWarrantyMonths() + "m";
                String line = String.format("%-6d %-26s %8.2f %8d %-14s %-18s",
                        p.getId(), p.getName(), p.getUnitPrice(), p.getQuantity(), type, extra);
                sb.append(padl(line, width)).append("\n");
            }
        }

        sb.append(padl("-".repeat(header.length()), width)).append("\n");
        sb.append(padl(String.format("TOTAL INVENTORY VALUE: R %.2f", manager.totalInventoryValue()), width)).append("\n");
        sb.append(border);

        return sb.toString();
    }

    // pad-left to keep everything inside the box width without centering
    private static String padl(String s, int width) {
        if (s.length() >= width - 2) {
            // truncate conservatively and leave room for borders
            s = s.substring(0, Math.min(s.length(), width - 3));
        }
        StringBuilder line = new StringBuilder();
        line.append("*").append(" ").append(s);
        int remaining = width - 2 - s.length();
        for (int i = 0; i < remaining - 1; i++) line.append(" ");
        line.append("*");
        return line.toString();
    }
}
