package com.lms.service;

import com.lms.bean.*;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

public class LibraryService {

    private List<Book> books = new ArrayList<>();
    private List<Member> members = new ArrayList<>();

    public void addBook(int id, String title, String author, int copies) {

        for (Book b : books) {
            if (b.getBookId() == id) {
                System.out.println("Book ID already exists!");
                return;
            }
        }

        books.add(new Book(id, title, author, copies));
        System.out.println("Book added successfully.");
    }

    public void registerMember(int id, String name) {

        for (Member m : members) {
            if (m.getMemberId() == id) {
                System.out.println("Member ID already exists!");
                return;
            }
        }

        members.add(new Member(id, name));
        System.out.println("Member registered successfully.");
    }

    public void borrowBook(int memberId, int bookId) {

        Member member = findMember(memberId);
        Book book = findBook(bookId);

        if (member == null || book == null) {
            System.out.println("Member or Book not found!");
            return;
        }

        if (member.getBorrowedBooks().size() >= 3) {
            System.out.println("Cannot borrow more than 3 books!");
            return;
        }

        for (BorrowBook r : member.getBorrowedBooks()) {
            if (r.getBookId() == bookId) {
                System.out.println("Book already borrowed!");
                return;
            }
        }

        if (book.getAvailableCopies() <= 0) {
            System.out.println("No copies available!");
            return;
        }

        BorrowBook record = new BorrowBook(bookId, LocalDate.now());
        member.addBorrowRecord(record);
        book.borrowBook(memberId);

        System.out.println("Book borrowed successfully.");
    }

    public void returnBook(int memberId, int bookId) {

        Member member = findMember(memberId);
        Book book = findBook(bookId);

        if (member == null || book == null) {
            System.out.println("Member or Book not found!");
            return;
        }

        BorrowBook record = null;

        for (BorrowBook r : member.getBorrowedBooks()) {
            if (r.getBookId() == bookId) {
                record = r;
                break;
            }
        }

        if (record == null) {
            System.out.println("This book was not borrowed!");
            return;
        }

        long overdueDays = ChronoUnit.DAYS.between(
                record.getDueDate(), LocalDate.now());

        if (overdueDays > 0) {
            System.out.println("Fine: Rs." + overdueDays * 2);
        } else {
            System.out.println("Returned without fine.");
        }

        member.removeBorrowRecord(bookId);
        book.returnBook(memberId);
    }

    public void searchBook(String keyword) {

        for (Book b : books) {
            if (b.getTitle().toLowerCase().contains(keyword.toLowerCase()) ||
                b.getAuthor().toLowerCase().contains(keyword.toLowerCase())) {
                b.display();
            }
        }
    }

    public void memberReport(int memberId) {

        Member member = findMember(memberId);

        if (member == null) {
            System.out.println("Member not found!");
            return;
        }

        for (BorrowBook r : member.getBorrowedBooks()) {
            System.out.println("Book ID: " + r.getBookId() +
                    " | Borrowed: " + r.getBorrowDate() +
                    " | Due: " + r.getDueDate());
        }
    }

    public void bookReport(int bookId) {

        Book book = findBook(bookId);

        if (book == null) {
            System.out.println("Book not found!");
            return;
        }

        book.display();
        System.out.println("Borrowed by Members: " + book.getBorrowedMembers());
    }

    public void topBorrowers() {

        Collections.sort(members, (m1, m2) ->
                m2.getTotalBorrowed() - m1.getTotalBorrowed());

        for (Member m : members) {
            System.out.println(m.getMemberId() + " | " +
                    m.getName() + " | Total Borrowed: " +
                    m.getTotalBorrowed());
        }
    }

    private Book findBook(int id) {
        for (Book b : books)
            if (b.getBookId() == id)
                return b;
        return null;
    }

    private Member findMember(int id) {
        for (Member m : members)
            if (m.getMemberId() == id)
                return m;
        return null;
    }
}