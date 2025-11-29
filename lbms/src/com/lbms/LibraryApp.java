package com.lbms;

import com.lbms.exception.*;
import com.lbms.model.*;
import com.lbms.service.LibraryService;

import java.util.Scanner;

// Main application demonstrating all Java concepts
public class LibraryApp {
    private final LibraryService library;
    private final Scanner scanner;
    
    public LibraryApp() {
        this.library = new LibraryService();
        this.scanner = new Scanner(System.in);
    }
    
    public static void main(String[] args) {
        System.out.println("=== Library Management System ===");
        
        var app = new LibraryApp(); // LVTI demonstration
        app.initializeSampleData();
        app.runDemo();
    }
    
    private void initializeSampleData() {
        System.out.println("\nInitializing sample data...");
        
        try {
            // Create sample books using different constructors
            var book1 = new Book(
                ISBN.of("9780134685991"),
                "Effective Java",
                new String[]{"Joshua Bloch"},
                new BookType.NonFiction("Programming"),
                "Addison-Wesley"
            );
            book1.addTag("java", "programming", "best-practices"); // varargs
            
            var book2 = new Book(
                ISBN.of("9780135166307"), 
                "Clean Code", 
                "Robert C. Martin"
            );
            
            library.addBooks(book1, book2); // varargs
            
            // Create members demonstrating inheritance
            var student = new Member("STU001", "Alice", "Johnson", MemberType.STUDENT);
            var faculty = new Member("FAC001", "Dr. Bob", "Smith", MemberType.FACULTY);
            
            library.addMember(student);
            library.addMember(faculty);
            
            System.out.println("Sample data initialized!");
            
        } catch (LibraryException e) {
            System.err.println("Error: " + e.getMessage() + " [" + e.getErrorCode() + "]");
        }
    }
    
    private void runDemo() {
        System.out.println("\n=== Interactive Demo ===");
        System.out.println("1. Search books");
        System.out.println("2. Borrow book"); 
        System.out.println("3. View statistics");
        System.out.println("4. Exit");
        
        while (true) {
            System.out.print("\nEnter choice (1-4): ");
            
            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());
                
                switch (choice) {
                    case 1 -> handleSearch();
                    case 2 -> handleBorrow();
                    case 3 -> handleStats();
                    case 4 -> {
                        System.out.println("Thank you!");
                        return;
                    }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
    
    private void handleSearch() {
        System.out.print("Enter search query: ");
        String query = scanner.nextLine().trim();
        
        var results = library.search(query);
        
        if (results.isEmpty()) {
            System.out.println("No books found.");
        } else {
            System.out.println("Found " + results.size() + " books:");
            results.forEach(book -> 
                System.out.println("- " + book.getTitle() + " [" + book.getStatus() + "]")
            );
        }
    }
    
    private void handleBorrow() {
        System.out.print("Member ID: ");
        String memberId = scanner.nextLine().trim();
        System.out.print("Book ISBN: ");
        String isbn = scanner.nextLine().trim();
        
        try {
            var transaction = library.borrowBook(memberId, isbn);
            System.out.println("Book borrowed! Transaction: " + transaction.transactionId());
        } catch (LibraryException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private void handleStats() {
        var stats = library.getStatistics();
        System.out.println(stats.getSummary());
    }
}