package com.lbms.exception;

// Checked exception
public class LibraryException extends Exception {
    private static final long serialVersionUID = 1L;
    private final String errorCode;

    public LibraryException(String message) {
        super(message);
        this.errorCode = "LIB_001";
    }

    public LibraryException(String message, String errorCode) {
        super(message);
        this.errorCode = errorCode;
    }

    public String getErrorCode() {
        return errorCode;
    }
}