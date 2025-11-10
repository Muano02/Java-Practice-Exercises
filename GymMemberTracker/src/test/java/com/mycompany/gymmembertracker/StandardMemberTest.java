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
// Unit tests for StandardMember class
public class StandardMemberTest {

    @Test
    void testTypeAndFee() {
        // Create a Standard member
        StandardMember member = new StandardMember(1, "John", LocalDate.now());

        // Verify membership type and monthly fee
        assertEquals("Standard", member.getType());
        assertEquals(300, member.getMonthlyFee());
    }

    @Test
    void testDaysLeft() {
        // Create a Standard member with join date 1 month ago
        LocalDate join = LocalDate.now().minusMonths(1);
        StandardMember member = new StandardMember(1, "John", join);

        // Days left should be non-negative (3 months expiry)
        assertTrue(member.daysLeft() >= 0);
    }

    @Test
    void testExtendMembership() {
        // Create a Standard member
        StandardMember member = new StandardMember(1, "John", LocalDate.now());

        // Store current days left
        long before = member.daysLeft();

        // Extend membership by 1 month
        member.extendMembership(1);

        // Days left should increase after extension
        long after = member.daysLeft();
        assertTrue(after > before);
    }
}
