package com.lbms.model;

// Enum demonstrating enum usage
public enum BookStatus {
    AVAILABLE("Available for borrowing"),
    BORROWED("Currently borrowed"),
    RESERVED("Reserved for member"),
    MAINTENANCE("Under maintenance");
    
    private final String description;
    
    BookStatus(String description) {
        this.description = description;
    }
    
    public String getDescription() {
        return description;
    }
    
    public boolean isAvailableForBorrowing() {
        return this == AVAILABLE;
    }
}