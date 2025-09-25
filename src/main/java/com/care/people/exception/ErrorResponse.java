package com.care.people.exception;

/**
 * Standard DTO for sending structured error details in API responses.
 *  <p>This class is used by {@code PeopleGlobalException} to ensure all errors
 *  returned by the PeopleCare API follow a consistent format. It helps clients
 *  to debug issues easily by providing metadata such as requestId and timestamp.
 */

public class ErrorResponse {

    private int statusCode;
    private String error;
    private String message;
    private String requestId;
    private String serviceUrl;
    private String responseDateTime;
    private Object errorDetails;

    // --- Getters and setters here ---

    // Static factory method for convenience
    public static ErrorResponse of(int statusCode,
                                   String error,
                                   String message,
                                   String requestId,
                                   String serviceUrl,
                                   String responseDateTime,
                                   Object errorDetails) {
        ErrorResponse r = new ErrorResponse();
        r.statusCode = statusCode;
        r.error = error;
        r.message = message;
        r.requestId = requestId;
        r.serviceUrl = serviceUrl;
        r.responseDateTime = responseDateTime;
        r.errorDetails = errorDetails;
        return r;
    }
}
