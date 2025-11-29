package com.lbms.model;

import java.util.Objects;

// Immutable class demonstrating immutability patterns
public final class ISBN {
    private final String value;
    private final boolean isValid;
    
    private ISBN(String value, boolean isValid) {
        this.value = value;
        this.isValid = isValid;
    }
    
    // Static factory method for immutable objects
    public static ISBN of(String isbn) {
        if (isbn == null) {
            throw new IllegalArgumentException("ISBN cannot be null");
        }
        
        String cleaned = isbn.replaceAll("[^0-9X]", "").toUpperCase();
        boolean valid = cleaned.length() == 10 || cleaned.length() == 13;
        return new ISBN(cleaned, valid);
    }
    
    public String getValue() {
        return value;
    }
    
    public boolean isValid() {
        return isValid;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        var other = (ISBN) obj; // LVTI demonstration
        return Objects.equals(value, other.value);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
    
    @Override
    public String toString() {
        return "ISBN{" + value + "}";
    }
}