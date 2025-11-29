package com.lbms.service;

import com.lbms.exception.*;
import com.lbms.model.*;

import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

// Service class demonstrating lambdas, predicates, streams
public class LibraryService implements Searchable<Book> {
    private final Map<String, Book> books;
    private final Map<String, Member> members;
    private final List<BookTransaction> transactions;
    private int nextTransactionId;
    
    public LibraryService() {
        this.books = new HashMap<>();
        this.members = new HashMap<>();
        this.transactions = new ArrayList<>();
        this.nextTransactionId = 1;
    }
    
    // Method overloading with varargs
    public void addBook(Book book) throws LibraryException {
        if (book == null) throw new LibraryException("Book cannot be null");
        books.put(book.getIsbn().getValue(), book);
    }
    
    public void addBooks(Book... books) throws LibraryException { // Varargs
        for (Book book : books) {
            addBook(book);
        }
    }
    
    public void addMember(Member member) throws LibraryException {
        if (member == null) throw new LibraryException("Member cannot be null");
        members.put(member.getMemberId(), member);
    }
    
    public Optional<Book> findBookByISBN(String isbn) {
        return Optional.ofNullable(books.get(isbn));
    }
    
    // Implementing Searchable interface
    @Override
    public List<Book> search(String query) {
        if (query == null || query.trim().isEmpty()) {
            return new ArrayList<>();
        }
        
        return books.values().stream()
                .filter(book -> book.getTitle().toLowerCase().contains(query.toLowerCase()))
                .sorted() // Uses Book's Comparable implementation
                .collect(Collectors.toList());
    }
    
    // Lambda and Predicate demonstrations
    public List<Book> searchByPredicate(Predicate<Book> predicate) {
        return books.values().stream()
                .filter(predicate)
                .sorted(Book::compareTo) // Method reference
                .collect(Collectors.toList());
    }
    
    public List<Book> getAvailableBooks() {
        return searchByPredicate(book -> book.getStatus() == BookStatus.AVAILABLE);
    }
    
    public BookTransaction borrowBook(String memberId, String isbn) throws LibraryException {
        Member member = members.get(memberId);
        if (member == null) throw new LibraryException("Member not found: " + memberId);
        
        Book book = books.get(isbn);
        if (book == null) throw new LibraryException("Book not found: " + isbn);
        
        // Switch expression demonstration
        String error = switch (book.getStatus()) {
            case AVAILABLE -> null;
            case BORROWED -> "Book already borrowed";
            case RESERVED -> "Book is reserved";
            case MAINTENANCE -> "Book under maintenance";
        };
        
        if (error != null) throw new LibraryException(error);
        
        if (!member.canBorrowMore()) {
            throw new LibraryException("Member borrowing limit reached");
        }
        
        // Create transaction
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime due = now.plusDays(member.getMemberType().getMaxDays());
        
        var transaction = new BookTransaction(
            String.valueOf(nextTransactionId++),
            memberId, isbn, now, due
        );
        
        book.setStatus(BookStatus.BORROWED);
        transactions.add(transaction);
        member.addTransaction(transaction);
        
        return transaction;
    }
    
    public LibraryStats getStatistics() {
        var totalBooks = books.size();
        var available = (int) books.values().stream()
                .filter(book -> book.getStatus() == BookStatus.AVAILABLE)
                .count();
        var borrowed = totalBooks - available;
        var totalMembers = members.size();
        var activeTransactions = (int) transactions.stream()
                .filter(t -> !t.isReturned())
                .count();
        
        return new LibraryStats(totalBooks, available, borrowed, totalMembers, activeTransactions);
    }
    
    public Collection<Book> getAllBooks() {
        return Collections.unmodifiableCollection(books.values());
    }
    
    public Collection<Member> getAllMembers() {
        return Collections.unmodifiableCollection(members.values());
    }
}