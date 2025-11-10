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
// Unit tests for MemberManager class
public class MemberManagerTest {

    @Test
    void testAddAndFindMember() {
        // Create manager with capacity of 5
        MemberManager manager = new MemberManager(5);

        // Add a standard member
        Member member = new StandardMember(1, "Tom", LocalDate.now());
        assertTrue(manager.addMember(member));  // Check member added successfully

        // Verify that member can be found by ID
        assertEquals("Tom", manager.findById(1).getName());
    }

    @Test
    void testDeleteMember() {
        // Create manager and add a premium member
        MemberManager manager = new MemberManager(5);
        Member member = new PremiumMember(2, "Alice", LocalDate.now());
        manager.addMember(member);

        // Delete the member and verify
        assertTrue(manager.deleteById(2));
        assertNull(manager.findById(2));  // Member should no longer exist
    }

    @Test
    void testSearchByName() {
        // Create manager and add members
        MemberManager manager = new MemberManager(5);
        manager.addMember(new StandardMember(1, "Tommy", LocalDate.now()));
        manager.addMember(new PremiumMember(2, "Alice", LocalDate.now()));

        // Search by name "Tom" should return 1 result
        assertEquals(1, manager.searchByName("Tom").length);

        // Search by name "Bob" should return 0 results
        assertEquals(0, manager.searchByName("Bob").length);
    }

    @Test
    void testGetAll() {
        // Create manager and add members
        MemberManager manager = new MemberManager(5);
        manager.addMember(new StandardMember(1, "Tommy", LocalDate.now()));
        manager.addMember(new PremiumMember(2, "Alice", LocalDate.now()));

        // Verify getAll returns all members added
        assertEquals(2, manager.getAll().length);
    }
}
