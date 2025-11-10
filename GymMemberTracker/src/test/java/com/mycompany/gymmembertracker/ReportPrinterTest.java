/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gymmembertracker;

import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;

import org.junit.jupiter.api.Test;

/**
 *
 * @author muano
 */

// Unit tests for ReportPrinter class
public class ReportPrinterTest {

    @Test
    void testEmptyReport() {
        // Create a manager with no members
        MemberManager manager = new MemberManager(5);

        // Generate report
        String report = ReportPrinter.buildReport(manager);

        // Report should indicate no members found
        assertTrue(report.contains("No members found."));
    }

    @Test
    void testReportWithMembers() {
        // Create a manager and add members
        MemberManager manager = new MemberManager(5);
        manager.addMember(new StandardMember(1, "Tom", LocalDate.now()));
        manager.addMember(new PremiumMember(2, "Alice", LocalDate.now()));

        // Generate report
        String report = ReportPrinter.buildReport(manager);

        // Report should contain title and member names
        assertTrue(report.contains("FitTrack: Gym Membership Report"));
        assertTrue(report.contains("Tom"));
        assertTrue(report.contains("Alice"));
    }

    @Test
    void testReportDaysLeft() {
        // Create manager and add a member
        MemberManager manager = new MemberManager(5);
        manager.addMember(new StandardMember(1, "Tom", LocalDate.now()));

        // Generate report
        String report = ReportPrinter.buildReport(manager);

        // Report should include the member row with proper formatting
        assertTrue(report.matches("(?s).*\\* .*Tom.*\\*.*")); // Contains Tom row
    }
}

