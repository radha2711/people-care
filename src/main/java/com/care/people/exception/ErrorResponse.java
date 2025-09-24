package com.care.people.exception;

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
