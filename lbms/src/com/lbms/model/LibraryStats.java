package com.lbms.model;

/**
 * Record demonstrating simple data carrier with static factory methods
 */
public record LibraryStats(
    int totalBooks,
    int availableBooks,
    int borrowedBooks,
    int totalMembers,
    int activeTransactions
) {
    
    // Static factory method
    public static LibraryStats empty() {
        return new LibraryStats(0, 0, 0, 0, 0);
    }
    
    // Computed property
    public double availabilityRate() {
        return totalBooks > 0 ? (double) availableBooks / totalBooks * 100 : 0.0;
    }
    
    public String getSummary() {
        return String.format(
            "Library Stats: %d total books (%.1f%% available), %d members, %d active loans",
            totalBooks, availabilityRate(), totalMembers, activeTransactions
        );
    }
}