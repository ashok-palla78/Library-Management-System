package com.lbms.model;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Record demonstrating records (Java 14+) with custom methods
 */
public record BookTransaction(
    String transactionId,
    String memberId,
    String bookId,
    LocalDateTime borrowDate,
    LocalDateTime dueDate,
    LocalDateTime returnDate,
    double fine
) {
    
    // Compact constructor for validation
    public BookTransaction {
        Objects.requireNonNull(transactionId, "Transaction ID cannot be null");
        Objects.requireNonNull(memberId, "Member ID cannot be null");
        Objects.requireNonNull(bookId, "Book ID cannot be null");
        Objects.requireNonNull(borrowDate, "Borrow date cannot be null");
        Objects.requireNonNull(dueDate, "Due date cannot be null");
        
        if (fine < 0) {
            throw new IllegalArgumentException("Fine cannot be negative");
        }
    }
    
    // Custom constructor
    public BookTransaction(String transactionId, String memberId, String bookId, 
                          LocalDateTime borrowDate, LocalDateTime dueDate) {
        this(transactionId, memberId, bookId, borrowDate, dueDate, null, 0.0);
    }
    
    // Custom methods in records
    public boolean isOverdue() {
        return returnDate == null && LocalDateTime.now().isAfter(dueDate);
    }
    
    public boolean isReturned() {
        return returnDate != null;
    }
    
    public BookTransaction withReturn(LocalDateTime returnTime, double calculatedFine) {
        return new BookTransaction(transactionId, memberId, bookId, 
                                 borrowDate, dueDate, returnTime, calculatedFine);
    }
}