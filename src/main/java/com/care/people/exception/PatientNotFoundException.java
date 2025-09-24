package com.care.people.exception;

import com.care.people.util.Constants;
import org.springframework.http.HttpStatus;

public class PatientNotFoundException extends RuntimeException {

    private final HttpStatus status;
    private final String error;

    public PatientNotFoundException(long id) {
        super("Patient with ID " + id + Constants.NOT_FOUND); // detailed message
        this.error = "Patient Not Found";                     // short error label
        this.status = HttpStatus.NOT_FOUND;                   // 404
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getError() {
        return error;
    }
}
