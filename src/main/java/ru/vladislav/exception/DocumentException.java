package ru.vladislav.exception;

public class DocumentException extends RuntimeException {
    public DocumentException(String message) {
        super(message);
    }
}