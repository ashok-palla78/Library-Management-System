package com.lbms.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

/**
 * Member class demonstrating inheritance, super() vs super., polymorphism
 */
public class Member extends Person implements Comparable<Member> {
    private String memberId;
    private MemberType memberType;
    private LocalDateTime registrationDate;
    private List<BookTransaction> transactions;
    private double totalFines;
    
    // Constructor demonstrating super() call
    public Member(String memberId, String firstName, String lastName, MemberType memberType) {
        super(firstName, lastName); // super() - calling parent constructor
        this.memberId = memberId;
        this.memberType = memberType;
        this.registrationDate = LocalDateTime.now();
        this.transactions = new ArrayList<>();
        this.totalFines = 0.0;
    }
    
    // Full constructor
    public Member(String memberId, String firstName, String lastName, String email, 
                  LocalDate dateOfBirth, MemberType memberType) {
        super(firstName, lastName, email, dateOfBirth); // super() with parameters
        this.memberId = memberId;
        this.memberType = memberType;
        this.registrationDate = LocalDateTime.now();
        this.transactions = new ArrayList<>();
        this.totalFines = 0.0;
    }
    
    // Getters
    public String getMemberId() { return memberId; }
    public MemberType getMemberType() { return memberType; }
    public LocalDateTime getRegistrationDate() { return registrationDate; }
    public double getTotalFines() { return totalFines; }
    
    // Defensive copying for collections
    public List<BookTransaction> getTransactions() {
        return new ArrayList<>(transactions); // Defensive copy
    }
    
    // Setters
    public void setMemberType(MemberType memberType) {
        this.memberType = memberType;
    }
    
    // Business methods
    public void addTransaction(BookTransaction transaction) {
        this.transactions.add(transaction);
        if (transaction.fine() > 0) {
            this.totalFines += transaction.fine();
        }
    }
    
    public void payFine(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Fine amount cannot be negative");
        }
        this.totalFines = Math.max(0, this.totalFines - amount);
    }
    
    public int getActiveTransactions() {
        return (int) transactions.stream()
                .filter(t -> !t.isReturned())
                .count();
    }
    
    public boolean canBorrowMore() {
        return getActiveTransactions() < memberType.getMaxBooks();
    }
    
    // Overriding parent method - demonstrating polymorphism
    @Override
    public String getDisplayName() {
        // Using super. to call parent method
        String parentDisplay = super.getDisplayName(); // super. - calling parent method
        return String.format("%s [%s - %s]", parentDisplay, memberId, memberType);
    }
    
    // Implementing Comparable interface
    @Override
    public int compareTo(Member other) {
        // Compare by member ID first, then by last name
        int idComparison = this.memberId.compareTo(other.memberId);
        if (idComparison != 0) {
            return idComparison;
        }
        return super.getLastName().compareTo(other.getLastName());
    }
    
    // Overriding equals (demonstrates polymorphism)
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Member)) return false;
        
        // Call parent equals first
        if (!super.equals(obj)) return false;
        
        Member member = (Member) obj;
        return Objects.equals(memberId, member.memberId) &&
               memberType == member.memberType;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), memberId, memberType);
    }
    
    // Overriding toString (demonstrates polymorphism)
    @Override
    public String toString() {
        return "Member{" +
               "memberId='" + memberId + '\'' +
               ", memberType=" + memberType +
               ", registrationDate=" + registrationDate +
               ", activeTransactions=" + getActiveTransactions() +
               ", totalFines=" + totalFines +
               ", person=" + super.toString() + // super. to call parent toString
               '}';
    }
}