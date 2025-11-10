/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.randomaccessread;

/**
 *
 * @author muano
 */
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Scanner;

public class RandomAccessFileRead {

    static final int RECORD_SIZE = 4 + (20 + 20 + 20) * 2;
    static final int MAX_RECORDS = 100;

    public static void main(String[] args) throws IOException {
        Scanner input = new Scanner(System.in);
        RandomAccessFile raf = new RandomAccessFile("RandomData.dat", "r");

        if (raf.length() < RECORD_SIZE) {
            System.out.println("No records found in the file.");
            raf.close();
            input.close();
            return;
        }

        boolean continueReading = true;
        while (continueReading) {
            int primaryKey;
            while (true) {
                System.out.print("\nEnter primary key to view record (0-" + (MAX_RECORDS - 1) + "): ");
                if (input.hasNextInt()) {
                    primaryKey = input.nextInt();
                    input.nextLine();
                    if (primaryKey >= 0 && primaryKey < MAX_RECORDS) break;
                } else {
                    input.next(); // clear invalid input
                }
                System.out.println("Invalid primary key. Try again.");
            }

            // Seek and read record
            raf.seek(primaryKey * RECORD_SIZE);
            int key = raf.readInt();
            String field1 = readFixedString(raf, 20).trim();
            String field2 = readFixedString(raf, 20).trim();
            String field3 = readFixedString(raf, 20).trim();

            if (key == 0) {
                System.out.println("No record found at this primary key.");
            } else {
                System.out.println("\nPrimary Key: " + key);
                System.out.println("Field 1: " + field1);
                System.out.println("Field 2: " + field2);
                System.out.println("Field 3: " + field3);
            }

            // Ask if user wants to continue
            System.out.print("\nDo you want to view another record? (yes/no): ");
            String response = input.nextLine().trim().toLowerCase();
            if (!response.equals("yes") && !response.equals("y")) {
                continueReading = false;
            }
        }

        raf.close();
        input.close();
        System.out.println("Program ended.");
    }

    // Helper method to read fixed-length strings
    public static String readFixedString(RandomAccessFile raf, int length) throws IOException {
        char[] chars = new char[length];
        for (int i = 0; i < length; i++) {
            chars[i] = raf.readChar();
        }
        return new String(chars);
    }
}

