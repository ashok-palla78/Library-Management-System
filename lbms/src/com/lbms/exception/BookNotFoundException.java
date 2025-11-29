package com.lbms.exception;

// Unchecked exception
public class BookNotFoundException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    private final String isbn;
    
    public BookNotFoundException(String isbn) {
        super("Book not found: " + isbn);
        this.isbn = isbn;
    }
    
    public String getIsbn() {
        return isbn;
    }
}