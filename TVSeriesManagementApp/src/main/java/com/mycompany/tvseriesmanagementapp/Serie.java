package com.mycompany.tvseriesmanagementapp;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/**
 *
 * @author muano
 */

/*
 * Business logic for managing TV series in memory.
 * Keeps the list of series and offers capture, search, update, delete, and report.
 */
public class Serie {

    private final List<SeriesModel> seriesCollection = new ArrayList<>();

    // Gives access to the current list of series (mainly for tests/reporting).
    public List<SeriesModel> getSeriesCollection() {
        return seriesCollection;
    }

    // SECTION A required methods
    // Reads series details from the console and saves a new series.
    // public void CaptureSeries(Scanner scanner) {
    //     // Simple section header
    public boolean CaptureSeries(Scanner scanner) {
        int boxWidth = 70; // width of the box
        String borderLine = "┌" + "─".repeat(boxWidth) + "┐";
        String emptyLine = "│" + " ".repeat(boxWidth) + "│";

        // Header
        System.out.println(borderLine);
        System.out.printf("│ %-68s │%n", "CAPTURE A NEW SERIES");
        System.out.printf("│ %-68s │%n", "*******************************************");
        System.out.println(emptyLine);

        // --- Series ID ---
        System.out.print("│ Enter the series id: ");
        String id = scanner.nextLine().trim();

        // --- Series Name ---
        System.out.print("│ Enter the series name: ");
        String name = scanner.nextLine().trim();

        // --- Age Restriction ---
        String age = promptValidAge(scanner, boxWidth);

        // --- Number of Episodes ---
        System.out.print("│ Enter the number of episode for Extreme sports: ");
        String episodes = scanner.nextLine().trim();

        // Store in memory
        SeriesModel model = new SeriesModel(id, name, age, episodes);
        seriesCollection.add(model);

        // Confirmation inside the box
        System.out.printf("│ %-68s │%n", "Series processed successfully!!!");
        System.out.printf("│ %-68s │%n", "Enter (1) to launch menu or any key to exit");
        System.out.println("└" + "─".repeat(boxWidth) + "┘");

        String again = scanner.nextLine().trim();
        return "1".equals(again);

    }

    // Finds a series by id. Returns null if not found.
    public SeriesModel SearchSeries(String seriesId) {
        Optional<SeriesModel> match = seriesCollection.stream()
                .filter(s -> s.SeriesId.equals(seriesId))
                .findFirst();
        return match.orElse(null);
    }

    // Handles console prompts for searching and prints the result.
    public boolean SearchSeries(Scanner scanner) {
        int boxWidth = 70; // width of the box
        String borderLine = "┌" + "─".repeat(boxWidth) + "┐";

        // Print top border
        System.out.println(borderLine);

        //Prompt for ID on same line
        System.out.print("│ Enter the series id to search: ");
        String id = scanner.nextLine().trim();

        // now close the box line properly
        System.out.println("│" + " ".repeat(68 - ("Enter the series id to search: ".length() + id.length())) + "│");

        // Star line
        System.out.println("│" + "*".repeat(boxWidth) + "│");

        // Search
        SeriesModel found = SearchSeries(id);

        if (found != null) {
            // Series details
            System.out.printf("│ %-68s │%n", "SERIES ID: " + found.SeriesId);
            System.out.printf("│ %-68s │%n", "SERIES NAME: " + found.SeriesName);
            System.out.printf("│ %-68s │%n", "SERIES AGE RESTRICTION: " + found.SeriesAge);
            System.out.printf("│ %-68s │%n", "SERIES NUMBER OF EPISODE: " + found.SeriesNumberOfEpisode);
        } else {
            System.out.printf("│ %-68s │%n", "Series with Series Id: " + id + " was not found!");
        }

        // --- Star line at bottom ---
        System.out.println("│" + "*".repeat(boxWidth) + "│");

        // Exit prompt
        System.out.printf("│ %-68s │%n", "Enter (1) to launch menu or any other key to exit");
        System.out.println("└" + "─".repeat(boxWidth) + "┘");
        String again = scanner.nextLine().trim();
        return "1".equals(again);
    }

    // Updates the series fields if it exists. Returns true when updated.
    public boolean UpdateSeries(String seriesId, String newName, String newAge, String newEpisodes) {
        // Try to find the existing series by id
        SeriesModel existing = SearchSeries(seriesId);
        if (existing == null) {
            return false;
        }
        // Update only provided fields
        if (newName != null) {
            existing.SeriesName = newName;
        }
        if (newAge != null) {
            existing.SeriesAge = newAge;
        }
        if (newEpisodes != null) {
            existing.SeriesNumberOfEpisode = newEpisodes;
        }
        return true;
    }

    // Handles console prompts to update a series (name, age, episodes).
    public boolean UpdateSeries(Scanner scanner) {
        int boxWidth = 70;
        String borderLine = "┌" + "─".repeat(boxWidth) + "┐";

        System.out.println(borderLine);
        System.out.print("│ Enter the series Id to update: ");
        String id = scanner.nextLine().trim();

        SeriesModel existing = SearchSeries(id);
        if (existing == null) {
            System.out.printf("│ %-68s │%n", "Series with Series Id: " + id + " was not found!");
            System.out.printf("│ %-68s │%n", "Enter (1) to launch menu or any other key to exit");
            System.out.println("└" + "─".repeat(boxWidth) + "┘");
            String again = scanner.nextLine().trim();
            return "1".equals(again);
        }

        System.out.print("│ Enter the series name: ");
        String name = scanner.nextLine().trim();
        String age = promptValidAge(scanner, boxWidth);
        System.out.print("│ Enter the number of episodes: ");
        String episodes = scanner.nextLine().trim();

        UpdateSeries(id, name, age, episodes);

        System.out.printf("│ %-68s │%n", "Series updated successfully!");
        System.out.printf("│ %-68s │%n", "Enter (1) to launch menu or any other key to exit");
        System.out.println("└" + "─".repeat(boxWidth) + "┘");

        String again = scanner.nextLine().trim();
        return "1".equals(again);
    }

    // Removes a series by id. Returns true when a series was deleted.
    public boolean DeleteSeries(String seriesId) {
        // Locate series; if not found, return false
        SeriesModel existing = SearchSeries(seriesId);
        if (existing == null) {
            return false;
        }
        // Remove from the list and return true if removed
        return seriesCollection.remove(existing);
    }

    // Handles console prompts to delete a series with a confirmation step.
    public boolean DeleteSeries(Scanner scanner) {
        int boxWidth = 70; // width of the box (characters inside borders)
        String borderLine = "┌" + "─".repeat(boxWidth) + "┐";

        // Print header
        System.out.println(borderLine);

        // Ask for id
        System.out.print("│ Enter the series id to delete: ");
        String id = scanner.nextLine().trim();

        // now close the box line properly
        System.out.println("│" + " ".repeat(68 - ("Enter the series id to delete: ".length() + id.length())) + "│");

        // Ask for confirmation
        String prompt2 = "Are you sure you want to delete series " + id + "? Yes (y) to delete: ";
        System.out.print("│ " + prompt2);
        String confirm = scanner.nextLine().trim();
        System.out.println(" ".repeat(Math.max(0, boxWidth - prompt2.length() - confirm.length())) + "│");

        // Divider line
        System.out.printf("│ %-68s │%n", "*******************************************");

        // Perform delete if confirmed
        String resultMessage;
        if (confirm.equalsIgnoreCase("y")) {
            boolean deleted = DeleteSeries(id); // call your internal delete
            if (deleted) {
                resultMessage = "Series with Series Id: " + id + " WAS deleted!";
            } else {
                resultMessage = "Series with Series Id: " + id + " was not found!";
            }
        } else {
            resultMessage = "Delete cancelled.";
        }

        System.out.printf("│ %-68s │%n", resultMessage);
        System.out.printf("│ %-68s │%n", "*******************************************");
        System.out.printf("│ %-68s │%n", "Enter (1) to launch menu or any other key to exit");
        System.out.println("└" + "─".repeat(boxWidth) + "┘");

        // Capture input and return true if user wants to go back to menu
        String again = scanner.nextLine().trim();
        return "1".equals(again);
    }

    // Builds and returns a formatted report of all stored series.
    public String SeriesReport() {
        // Build up the report text block-by-block
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < seriesCollection.size(); i++) {
            SeriesModel s = seriesCollection.get(i);
            // Header per series
            sb.append("\nSeries " + (i + 1) + " \n");
            sb.append("*******************************************************************************************\n");
            // Fields in the required format
            sb.append("SERIES ID: " + s.SeriesId + "\n");
            sb.append("SERIES NAME: " + s.SeriesName + "\n");
            sb.append("SERIES AGE RESTRICTION: " + s.SeriesAge + "\n");
            sb.append("NUMBER OF EPISODES:  " + s.SeriesNumberOfEpisode + "\n");
            sb.append("*******************************************************************************************\n");
        }
        return sb.toString();
    }

    // Prints a goodbye message to indicate the app is closing.
    public void ExitSeriesApplication() {
        System.out.println("Exiting application...");
    }

    // Validation helpers
    // Checks if the age string is a number between 2 and 18.
    public boolean isValidAge(String input) {
        try {
            // Attempt to parse; reject non-numeric input
            int age = Integer.parseInt(input.trim());
            // Age must be within 2..18 inclusive
            return age >= 2 && age <= 18;
        } catch (NumberFormatException ex) {
            return false;
        }
    }

    // Updated promptValidAge to print inside the box
    public String promptValidAge(Scanner scanner, int boxWidth) {
        while (true) {
            System.out.print("│ Enter the series age restriction (2-18): ");
            String ageInput = scanner.nextLine().trim();
            if (isValidAge(ageInput)) {
                return ageInput;
            }
            // Error messages inside the same box
            System.out.printf("│ %-68s │%n", "You have entered an incorrect series age!!!");
            System.out.printf("│ %-68s │%n", "Please re-enter the series age >>|");
        }
    }

//Print report 
    public boolean PrintSeriesReport(Scanner scanner) {
        int boxWidth = 70; // width of the box
        StringBuilder sb = new StringBuilder();

        // Menu header
        sb.append("Please select one of the following menu item:\n");
        sb.append("(1) Capture a new series.\n");
        sb.append("(2) Search for a series.\n");
        sb.append("(3) Update series age restriction.\n");
        sb.append("(4) Delete a series.\n");
        sb.append("(5) Print series report - 2025\n");
        sb.append("(6) Exit Application.\n\n");

        if (seriesCollection.isEmpty()) {
            // No series to show, print stars and message
            sb.append("*".repeat(boxWidth)).append("\n");
            sb.append("NO SERIES AVAILABLE TO DISPLAY\n");
            sb.append("*".repeat(boxWidth)).append("\n");
        } else {
            // Series details
            for (int i = 0; i < seriesCollection.size(); i++) {
                SeriesModel s = seriesCollection.get(i);
                sb.append("\n Series ").append(i + 1).append(" \n");
                sb.append("*".repeat(boxWidth)).append("\n");
                sb.append("SERIES ID: ").append(s.SeriesId).append("\n");
                sb.append("SERIES NAME: ").append(s.SeriesName).append("\n");
                sb.append("SERIES AGE RESTRICTION: ").append(s.SeriesAge).append("\n");
                sb.append("NUMBER OF EPISODES:  ").append(s.SeriesNumberOfEpisode).append("\n");
                sb.append("*".repeat(boxWidth)).append("\n");
            }
        }

        // Prompt for returning to menu
        sb.append("Enter (1) to launch menu or any other key to exit");

        // Split content into lines
        String[] lines = sb.toString().split("\n");

        // Print top border
        System.out.println("┌" + "─".repeat(boxWidth) + "┐");

        // Print each line inside the border
        for (String line : lines) {
            if (line.startsWith("*")) { // star line
                // Print full-width line touching the borders
                System.out.printf("│%s│%n", line);
            } else {
                // Normal text with padding
                System.out.printf("│ %-68s │%n", line);
            }
        }

        // Print bottom border
        System.out.println("└" + "─".repeat(boxWidth) + "┘");

        // Wait for user input to decide if they go back to menu
        String again = scanner.nextLine().trim();
        return "1".equals(again);
    }

}
