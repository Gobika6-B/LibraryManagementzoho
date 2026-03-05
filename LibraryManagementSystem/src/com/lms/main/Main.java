package com.lms.main;

import com.lms.service.LibraryService;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        LibraryService service = new LibraryService();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n1.Add Book");
            System.out.println("2.Register Member");
            System.out.println("3.Borrow Book");
            System.out.println("4.Return Book");
            System.out.println("5.Search Book");
            System.out.println("6.Member Report");
            System.out.println("7.Book Report");
            System.out.println("8.Top Borrowers");
            System.out.println("9.Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Book ID: ");
                    int bid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Title: ");
                    String title = sc.nextLine();
                    System.out.print("Author: ");
                    String author = sc.nextLine();
                    System.out.print("Copies: ");
                    int copies = sc.nextInt();
                    service.addBook(bid, title, author, copies);
                    break;

                case 2:
                    System.out.print("Member ID: ");
                    int mid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    service.registerMember(mid, name);
                    break;

                case 3:
                    System.out.print("Member ID: ");
                    mid = sc.nextInt();
                    System.out.print("Book ID: ");
                    bid = sc.nextInt();
                    service.borrowBook(mid, bid);
                    break;

                case 4:
                    System.out.print("Member ID: ");
                    mid = sc.nextInt();
                    System.out.print("Book ID: ");
                    bid = sc.nextInt();
                    service.returnBook(mid, bid);
                    break;

                case 5:
                    sc.nextLine();
                    System.out.print("Keyword: ");
                    String keyword = sc.nextLine();
                    service.searchBook(keyword);
                    break;

                case 6:
                    System.out.print("Member ID: ");
                    mid = sc.nextInt();
                    service.memberReport(mid);
                    break;

                case 7:
                    System.out.print("Book ID: ");
                    bid = sc.nextInt();
                    service.bookReport(bid);
                    break;

                case 8:
                    service.topBorrowers();
                    break;
            }

        } while (choice != 9);

        sc.close();
    }
}