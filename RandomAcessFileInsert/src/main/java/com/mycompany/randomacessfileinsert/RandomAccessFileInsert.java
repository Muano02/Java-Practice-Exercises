/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.randomacessfileinsert;

/**
 *
 * @author muano
 */
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Scanner;

public class RandomAccessFileInsert {

    static final int RECORD_SIZE = 4 + (20 + 20 + 20) * 2; // int + 3 strings (20 chars each * 2 bytes per char)
    static final int MAX_RECORDS = 100;

    public static void main(String[] args) throws IOException {
        Scanner input = new Scanner(System.in);
        RandomAccessFile raf = new RandomAccessFile("RandomData.dat", "rw");

        // 1️⃣ Create 100 blank records if file is empty
        if (raf.length() < MAX_RECORDS * RECORD_SIZE) {
            for (int i = 0; i < MAX_RECORDS; i++) {
                raf.seek(i * RECORD_SIZE);
                raf.writeInt(0);                  // primary key = 0 means empty
                writeFixedString(raf, "", 20);    // field1
                writeFixedString(raf, "", 20);    // field2
                writeFixedString(raf, "", 20);    // field3
            }
        }

        // 2️⃣ Allow user to enter records
        int numRecords = 0;
        while (true) {
            System.out.print("Enter number of records to insert (1-" + MAX_RECORDS + "): ");
            if (input.hasNextInt()) {
                numRecords = input.nextInt();
                input.nextLine();
                if (numRecords > 0 && numRecords <= MAX_RECORDS) break;
            } else {
                input.next(); // clear invalid input
            }
            System.out.println("Invalid number. Try again.");
        }

        for (int i = 0; i < numRecords; i++) {
            System.out.println("\nRecord " + (i + 1));

            int primaryKey;
            while (true) {
                System.out.print("Enter primary key (0-" + (MAX_RECORDS - 1) + "): ");
                if (input.hasNextInt()) {
                    primaryKey = input.nextInt();
                    input.nextLine();
                    if (primaryKey >= 0 && primaryKey < MAX_RECORDS) break;
                } else {
                    input.next(); // clear invalid input
                }
                System.out.println("Invalid primary key. Try again.");
            }

            String field1 = readValidatedString(input, "Enter field 1: ", 20);
            String field2 = readValidatedString(input, "Enter field 2: ", 20);
            String field3 = readValidatedString(input, "Enter field 3: ", 20);

            // Write record safely
            raf.seek(primaryKey * RECORD_SIZE);
            raf.writeInt(primaryKey);
            writeFixedString(raf, field1, 20);
            writeFixedString(raf, field2, 20);
            writeFixedString(raf, field3, 20);

            System.out.println("Record inserted at position " + primaryKey);
        }

        raf.close();
        input.close();
        System.out.println("All records inserted successfully!");
    }

    // Helper methods
    public static void writeFixedString(RandomAccessFile raf, String s, int length) throws IOException {
        StringBuilder sb = new StringBuilder(s);
        if (sb.length() > length) sb.setLength(length); // truncate if too long
        else while (sb.length() < length) sb.append(' '); // pad with spaces
        raf.writeChars(sb.toString());
    }

    public static String readValidatedString(Scanner input, String prompt, int maxLength) {
        String value;
        while (true) {
            System.out.print(prompt);
            value = input.nextLine().trim();
            if (!value.isEmpty() && value.length() <= maxLength) break;
            System.out.println("Invalid input. Must be 1-" + maxLength + " characters.");
        }
        return value;
    }
}

