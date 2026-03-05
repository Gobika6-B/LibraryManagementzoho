package com.lms.bean;

import java.time.LocalDate;

public class BorrowBook {

    private int bookId;
    private LocalDate borrowDate;
    private LocalDate dueDate;

    public BorrowBook(int bookId, LocalDate borrowDate) {
        this.bookId = bookId;
        this.borrowDate = borrowDate;
        this.dueDate = borrowDate.plusDays(14);
    }

    public int getBookId() { return bookId; }
    public LocalDate getBorrowDate() { return borrowDate; }
    public LocalDate getDueDate() { return dueDate; }
}