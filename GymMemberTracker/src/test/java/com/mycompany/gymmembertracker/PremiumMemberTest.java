/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gymmembertracker;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author muano
 */
// Unit tests for PremiumMember class
public class PremiumMemberTest {

    @Test
    void testTypeAndFee() {
        // Create a Premium member
        PremiumMember member = new PremiumMember(1, "Alice", LocalDate.now());

        // Verify membership type and monthly fee
        assertEquals("Premium", member.getType());
        assertEquals(500, member.getMonthlyFee());
    }

    @Test
    void testDaysLeft() {
        // Create a Premium member with join date 1 month ago
        PremiumMember member = new PremiumMember(1, "Alice", LocalDate.now().minusMonths(1));

        // Days left should be non-negative (expiry 12 months from join)
        assertTrue(member.daysLeft() >= 0);
    }

    @Test
    void testExtendMembership() {
        // Create a Premium member
        PremiumMember member = new PremiumMember(1, "Alice", LocalDate.now());

        // Store current days left
        long before = member.daysLeft();

        // Extend membership by 2 months
        member.extendMembership(2);

        // Days left should increase after extension
        long after = member.daysLeft();
        assertTrue(after > before);
    }
}
