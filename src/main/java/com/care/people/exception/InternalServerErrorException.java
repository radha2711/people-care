package com.care.people.exception;

import org.springframework.http.HttpStatus;

public class InternalServerErrorException extends RuntimeException {
    private final HttpStatus status;
    private final String error;

    public InternalServerErrorException(String message) {
        super(message);
        this.error = "Internal Server Error"; // short label
        this.status = HttpStatus.INTERNAL_SERVER_ERROR; // 500
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getError() {
        return error;
    }
}
