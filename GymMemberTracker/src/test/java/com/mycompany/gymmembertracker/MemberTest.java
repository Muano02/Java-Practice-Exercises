package com.mycompany.gymmembertracker;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author muano
 */
// Unit tests for the abstract Member class and its core functionality
public class MemberTest {

    @Test
    void testDaysLeftAndExtendMembership() {
        // Create a Standard member with join date today
        Member member = new StandardMember(1, "Tom", LocalDate.now());

        // Check initial days left (approx. 3 months for StandardMember)
        assertTrue(member.daysLeft() > 80);  // Should be around 90 days

        // Extend membership by 2 months
        member.extendMembership(2);

        // Days left should increase
        assertTrue(member.daysLeft() > 140); // Approx. 90 + 60 days
    }

    @Test
    void testGetters() {
        // Create a Premium member
        LocalDate joinDate = LocalDate.now();
        Member member = new PremiumMember(2, "Alice", joinDate);

        // Verify getters return correct values
        assertEquals(2, member.getId());
        assertEquals("Alice", member.getName());
        assertEquals(joinDate, member.getJoinDate());
        assertEquals(joinDate.plusMonths(12), member.getExpiryDate());
    }
}
