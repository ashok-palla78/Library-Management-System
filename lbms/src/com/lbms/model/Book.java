package com.lbms.model;

import java.time.LocalDate;
import java.util.*;

/**
 * Book class demonstrating classes, encapsulation, method overloading, varargs
 */
public class Book implements Comparable<Book> {
    private ISBN isbn;
    private String title;
    private String[] authors; // Array demonstration
    private BookType bookType;
    private BookStatus status;
    private LocalDate publicationDate;
    private String publisher;
    private int pageCount;
    private String location;
    private LocalDate addedDate;
    private Set<String> tags; // Using Java Collections API
    
    // Constructor demonstrating this() constructor chaining
    public Book(ISBN isbn, String title, String author) {
        this(isbn, title, new String[]{author}, new BookType.Fiction("General"), "Unknown Publisher");
    }
    
    // Constructor with varargs demonstration
    public Book(ISBN isbn, String title, BookType bookType, String publisher, String... authors) {
        this(isbn, title, authors, bookType, publisher);
    }
    
    // Main constructor
    public Book(ISBN isbn, String title, String[] authors, BookType bookType, String publisher) {
        this.isbn = isbn;
        this.title = title;
        this.authors = authors != null ? Arrays.copyOf(authors, authors.length) : new String[0]; // Defensive copying
        this.bookType = bookType;
        this.publisher = publisher;
        this.status = BookStatus.AVAILABLE;
        this.addedDate = LocalDate.now();
        this.tags = new HashSet<>();
        this.pageCount = 0;
    }
    
    // Getters demonstrating encapsulation
    public ISBN getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public BookType getBookType() { return bookType; }
    public BookStatus getStatus() { return status; }
    public LocalDate getPublicationDate() { return publicationDate; }
    public String getPublisher() { return publisher; }
    public int getPageCount() { return pageCount; }
    public String getLocation() { return location; }
    public LocalDate getAddedDate() { return addedDate; }
    
    // Defensive copying for arrays and collections
    public String[] getAuthors() {
        return Arrays.copyOf(authors, authors.length); // Defensive copy
    }
    
    public Set<String> getTags() {
        return new HashSet<>(tags); // Defensive copy
    }
    
    // Setters with validation
    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be null or empty");
        }
        this.title = title;
    }
    
    public void setStatus(BookStatus status) {
        this.status = status;
    }
    
    public void setPublicationDate(LocalDate publicationDate) {
        this.publicationDate = publicationDate;
    }
    
    public void setPageCount(int pageCount) {
        if (pageCount < 0) {
            throw new IllegalArgumentException("Page count cannot be negative");
        }
        this.pageCount = pageCount;
    }
    
    public void setLocation(String location) {
        this.location = location;
    }
    
    // Method overloading demonstration
    public void addTag(String tag) {
        if (tag != null && !tag.trim().isEmpty()) {
            this.tags.add(tag.toLowerCase());
        }
    }
    
    public void addTag(String... tags) { // Varargs
        for (String tag : tags) {
            addTag(tag);
        }
    }
    
    public void addTag(Collection<String> tags) {
        for (String tag : tags) {
            addTag(tag);
        }
    }
    
    // More method overloading
    public boolean hasAuthor(String author) {
        return hasAuthor(author, false);
    }
    
    public boolean hasAuthor(String author, boolean caseSensitive) {
        if (author == null) return false;
        
        for (String bookAuthor : authors) {
            if (caseSensitive) {
                if (author.equals(bookAuthor)) return true;
            } else {
                if (author.equalsIgnoreCase(bookAuthor)) return true;
            }
        }
        return false;
    }
    
    // LVTI demonstration (Local Variable Type Inference)
    public String getAuthorsString() {
        var stringBuilder = new StringBuilder(); // LVTI with var
        for (var i = 0; i < authors.length; i++) { // LVTI in loop
            if (i > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(authors[i]);
        }
        return stringBuilder.toString();
    }
    
    // Method using String and StringBuilder from Java Core API
    public String getDescription() {
        var description = new StringBuilder();
        description.append("Title: ").append(title).append("\n");
        description.append("Authors: ").append(getAuthorsString()).append("\n");
        description.append("ISBN: ").append(isbn.getValue()).append("\n");
        description.append("Publisher: ").append(publisher).append("\n");
        description.append("Status: ").append(status).append("\n");
        
        if (publicationDate != null) {
            description.append("Publication Date: ").append(publicationDate).append("\n");
        }
        
        if (!tags.isEmpty()) {
            description.append("Tags: ").append(String.join(", ", tags)).append("\n");
        }
        
        return description.toString();
    }
    
    // Business logic methods
    public boolean isAvailable() {
        return status == BookStatus.AVAILABLE && bookType.canBeBorrowed();
    }
    
    public boolean canBeBorrowed() {
        return isAvailable() && bookType.canBeBorrowed();
    }
    
    // Implementing Comparable
    @Override
    public int compareTo(Book other) {
        // Compare by title first, then by ISBN
        int titleComparison = this.title.compareTo(other.title);
        if (titleComparison != 0) {
            return titleComparison;
        }
        return this.isbn.getValue().compareTo(other.isbn.getValue());
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        Book book = (Book) obj;
        return Objects.equals(isbn, book.isbn);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }
    
    @Override
    public String toString() {
        return "Book{" +
               "isbn=" + isbn +
               ", title='" + title + '\'' +
               ", authors=" + Arrays.toString(authors) +
               ", bookType=" + bookType.getCategory() +
               ", status=" + status +
               ", publisher='" + publisher + '\'' +
               '}';
    }
}