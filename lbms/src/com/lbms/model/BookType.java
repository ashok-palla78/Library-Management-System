package com.lbms.model;

// Sealed class hierarchy (Java 17+)
public sealed class BookType permits BookType.Fiction, BookType.NonFiction, BookType.Reference {
    private final String category;
    private final boolean canBeBorrowed;
    
    protected BookType(String category, boolean canBeBorrowed) {
        this.category = category;
        this.canBeBorrowed = canBeBorrowed;
    }
    
    public String getCategory() { return category; }
    public boolean canBeBorrowed() { return canBeBorrowed; }
    
    public static final class Fiction extends BookType {
        private final String genre;
        
        public Fiction(String genre) {
            super("Fiction", true);
            this.genre = genre;
        }
        
        public String getGenre() { return genre; }
    }
    
    public static final class NonFiction extends BookType {
        private final String subject;
        
        public NonFiction(String subject) {
            super("Non-Fiction", true);
            this.subject = subject;
        }
        
        public String getSubject() { return subject; }
    }
    
    public static final class Reference extends BookType {
        public Reference() {
            super("Reference", false);
        }
    }
}