/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gymmembertracker;

import java.util.Arrays;

/**
 *
 * @author muano
 */
// Class to manage gym members
public class MemberManager {

    // Array to store members
    private Member[] members;

    // Current number of members
    private int size = 0;

    // Constructor to initialize MemberManager with a fixed capacity
    public MemberManager(int capacity) {
        this.members = new Member[capacity];
    }

    // Add a new member to the manager
    public boolean addMember(Member m) {
        if (size >= members.length) {
            return false; // Array full
        }
        members[size++] = m; // Add member and increment size
        return true;
    }

    // Find a member by ID
    public Member findById(int id) {
        for (int i = 0; i < size; i++) {
            if (members[i].getId() == id) {
                return members[i];
            }
        }
        return null; // Not found
    }

    // Delete a member by ID
    public boolean deleteById(int id) {
        for (int i = 0; i < size; i++) {
            if (members[i].getId() == id) {
                // Shift remaining members left
                for (int j = i; j < size - 1; j++) {
                    members[j] = members[j + 1];
                }
                members[--size] = null; // Reduce size and remove reference
                return true;
            }
        }
        return false; // Not found
    }

    // Search members by name (case-insensitive)
    public Member[] searchByName(String name) {
        return Arrays.stream(members, 0, size)
                .filter(m -> m.getName().toLowerCase().contains(name.toLowerCase()))
                .toArray(Member[]::new);
    }

    // Get all current members
    public Member[] getAll() {
        return Arrays.copyOf(members, size);
    }

    // Get total number of members
    public int totalMembers() {
        return size;
    }
}
