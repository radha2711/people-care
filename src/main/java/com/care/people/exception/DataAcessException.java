package com.care.people.exception;

import org.springframework.http.HttpStatus;

public class DataAcessException extends RuntimeException {

    private final HttpStatus status;
    private final String errorMessage;

    public DataAcessException(String message) {
        super(message); // sets exception message
        this.errorMessage = message;
        this.status = HttpStatus.INTERNAL_SERVER_ERROR; // default 500
    }

    public DataAcessException(String message, HttpStatus status) {
        super(message);
        this.errorMessage = message;
        this.status = status;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getErrorMessage() {
        return errorMessage;
    }
}
