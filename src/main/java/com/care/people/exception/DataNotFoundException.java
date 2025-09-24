package com.care.people.exception;



import com.care.people.util.Constants;
import org.springframework.http.HttpStatus;

public class DataNotFoundException extends Exception {
    private final HttpStatus status;
    private final String error;

    public DataNotFoundException(String entityName, Object id) {
        super(entityName + Constants.With_ID + id + Constants.NOT_FOUND);
        this.error = entityName + " not found";  // short, clean error
        this.status = HttpStatus.NOT_FOUND; // 404
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getError() {
        return error;
    }
}

