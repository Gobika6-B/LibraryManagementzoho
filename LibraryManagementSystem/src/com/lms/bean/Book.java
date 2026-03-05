package com.lms.bean;

import java.util.ArrayList;
import java.util.List;

public class Book {

    private int bookId;
    private String title;
    private String author;
    private int totalCopies;
    private int availableCopies;
    private List<Integer> borrowedMembers;

    public Book(int bookId, String title, String author, int copies) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.totalCopies = copies;
        this.availableCopies = copies;
        this.borrowedMembers = new ArrayList<>();
    }

    public int getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getAvailableCopies() { return availableCopies; }
    public List<Integer> getBorrowedMembers() { return borrowedMembers; }

    public void borrowBook(int memberId) {
        availableCopies--;
        borrowedMembers.add(memberId);
    }

    public void returnBook(int memberId) {
        availableCopies++;
        borrowedMembers.remove(Integer.valueOf(memberId));
    }

    public void display() {
        System.out.println(bookId + " | " + title + " | " + author +
                " | Available: " + availableCopies + "/" + totalCopies);
    }
}