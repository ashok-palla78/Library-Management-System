package com.lbms.model;

// Enum with fields and methods
public enum MemberType {
    STUDENT(3, 14, 0.50),
    FACULTY(10, 30, 0.25),
    STAFF(5, 21, 0.40),
    GUEST(1, 7, 1.00);
    
    private final int maxBooks;
    private final int maxDays;
    private final double finePerDay;
    
    MemberType(int maxBooks, int maxDays, double finePerDay) {
        this.maxBooks = maxBooks;
        this.maxDays = maxDays;
        this.finePerDay = finePerDay;
    }
    
    public int getMaxBooks() { return maxBooks; }
    public int getMaxDays() { return maxDays; }
    public double getFinePerDay() { return finePerDay; }
    
    public double calculateFine(int daysOverdue) {
        return daysOverdue > 0 ? daysOverdue * finePerDay : 0.0;
    }
}