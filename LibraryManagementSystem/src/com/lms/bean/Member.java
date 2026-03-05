package com.lms.bean;

import java.util.ArrayList;
import java.util.List;

public class Member {

    private int memberId;
    private String name;
    private List<BorrowBook> borrowedBooks;
    private int totalBorrowed;

    public Member(int memberId, String name) {
        this.memberId = memberId;
        this.name = name;
        this.borrowedBooks = new ArrayList<>();
        this.totalBorrowed = 0;
    }

    public int getMemberId() { return memberId; }
    public String getName() { return name; }
    public List<BorrowBook> getBorrowedBooks() { return borrowedBooks; }
    public int getTotalBorrowed() { return totalBorrowed; }

    public void addBorrowRecord(BorrowBook record) {
        borrowedBooks.add(record);
        totalBorrowed++;
    }

    public void removeBorrowRecord(int bookId) {
        borrowedBooks.removeIf(r -> r.getBookId() == bookId);
    }
}