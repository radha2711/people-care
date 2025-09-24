package com.care.people.exception;

import org.springframework.http.HttpStatus;

public class NoDataFoundException extends RuntimeException {

    private final HttpStatus status;
    private final String error;

    public NoDataFoundException(String message) {
        super(message); // full detailed message
        this.error = "No Data Found"; // short error label
        this.status = HttpStatus.NOT_FOUND; // 404
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getError() {
        return error;
    }
}
