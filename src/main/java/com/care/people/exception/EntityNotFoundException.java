package com.care.people.exception;

import com.care.people.util.Constants;
import org.springframework.http.HttpStatus;

public class EntityNotFoundException extends RuntimeException {
    private final HttpStatus status;
    private final String error;

    public EntityNotFoundException(String entityName, Object id) {
        super(entityName + Constants.With_ID + id + Constants.NOT_FOUND);
        this.error = "Entity Not Found";  // short error label
        this.status = HttpStatus.NOT_FOUND;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getError() {
        return error;
    }
}
