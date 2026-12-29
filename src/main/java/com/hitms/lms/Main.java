package com.hitms.lms;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        LibraryService library = new LibraryService();

        System.out.println("===== LIBRARY MANAGEMENT SYSTEM =====");

        System.out.println("\n1. ADD BOOK");
        System.out.println("Added: " + library.addBook("Clean Code", 3) + " copies of Clean Code");
        System.out.println("Added: " + library.addBook("The Matrix", 2) + " copies of The Matrix");

        System.out.println("\n2. ISSUE BOOK");
        try {
            int remaining = library.issueBook("Clean Code");
            System.out.println("Issued: Clean Code");
            System.out.println("Available copies: " + remaining);
        } catch (BookUnavailableException e) {
            System.out.println("Issue failed: " + e.getMessage());
        }

        System.out.println("\n3. RETURN BOOK");
        int returned = library.returnBook("Clean Code");
        System.out.println("Returned: Clean Code");
        System.out.println("Available copies: " + returned);

        System.out.println("\n4. OVERDUE NOTIFICATION");
        OverdueNotificationService notifier = new OverdueNotificationService();

        notifier.notifyIfOverdue(
            "Aisha Khan",
            "The Matrix",
            LocalDate.now().minusDays(3)
        );

        System.out.println("\n===== FINAL LIBRARY STATUS =====");
        System.out.println("Clean Code copies: " + library.getAvailableCopies("Clean Code"));
        System.out.println("The Matrix copies: " + library.getAvailableCopies("The Matrix"));
        System.out.println("\nDemo completed successfully.");
    }
}