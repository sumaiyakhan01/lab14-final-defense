package com.hitms.lms;

import java.time.LocalDate;

public class OverdueNotificationService {

    public void notifyIfOverdue(String borrower, String title, LocalDate dueDate) {

        if (dueDate.isBefore(LocalDate.now())) {
            System.out.println("[EMAIL] " + borrower
                + ", please return '" + title
                + "' -- it is overdue.");
        } else {
            System.out.println("Book '" + title + "' is not overdue.");
        }
    }
}