/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gymmembertracker;

import java.time.LocalDate;

/**
 *
 * @author muano
 */

// Class to build formatted membership reports
public class ReportPrinter {

    // Build a membership report for all members in the manager
    public static String buildReport(MemberManager manager) {
        Member[] members = manager.getAll();  // Get all members
        StringBuilder sb = new StringBuilder();
        String border = "*".repeat(50) + "\n";  // Top/bottom border

        // Title section
        sb.append(border);
        sb.append("* FitTrack: Gym Membership Report".formatted()).append("\n");
        sb.append("* Generated: ").append(LocalDate.now()).append("\n");
        sb.append(border);

        // No members case
        if (members.length == 0) {
            sb.append("No members found.\n");  // Must match unit test
        } else {
            // Header row for the table
            sb.append("* ID    Name                 Type       Join Date   Expiry Date  DaysLeft *\n");
            sb.append("*---------------------------------------------------------------*\n");

            // Member rows
            for (Member m : members) {
                sb.append("* ");  // Start of row
                sb.append(String.format("%-6d %-20s %-10s %-12s %-12s %-8d",
                        m.getId(), m.getName(), m.getType(),
                        m.getJoinDate(), m.getExpiryDate(), m.daysLeft()));
                sb.append(" *\n");  // End of row
            }
        }

        sb.append(border);  // Bottom border
        return sb.toString();
    }

    // (Optional) Method to center a line of text (not used in current report)
    private static String centerLine(String text, int width) {
        int padSize = (width - text.length()) / 2;
        return " ".repeat(Math.max(padSize, 0)) + text;
    }
}
