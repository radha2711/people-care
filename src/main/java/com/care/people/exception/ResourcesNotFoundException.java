package com.care.people.exception;

import org.springframework.http.HttpStatus;

/**
 * Custom exception for resource not found cases.
 */
public class ResourcesNotFoundException extends RuntimeException {

    private final HttpStatus status;
    private final String error;

    public ResourcesNotFoundException(String message) {
        super(message);                     // detailed message (e.g. "Doctor with ID 5 not found")
        this.error = "Resource Not Found";  // short error label
        this.status = HttpStatus.NOT_FOUND; // 404
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getError() {
        return error;
    }
}
