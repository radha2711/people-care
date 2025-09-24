package com.care.people.exception;
import com.care.people.exception.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.dao.DataAccessException;
import org.springframework.http.*;

import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.OffsetDateTime;
import java.util.UUID;

/**
 * Global exception handler for PeopleCare application.
 * Provides consistent error responses with requestId and error details.
 */
@RestControllerAdvice
public class PeopleGlobalException {

    // --- Utility Methods ---

    /**
     * Returns the request ID from the HTTP header "X-Request-Id" if provided,
     * otherwise generates a new random UUID. Used for tracing requests.
     */
    private static String getOrGenerateRequestId(HttpServletRequest request) {
        String id = request.getHeader("X-Request-Id");
        return (id == null || id.isBlank()) ? UUID.randomUUID().toString() : id;
    }

    /**
     * Returns the current timestamp in ISO-8601 format.
     */
    private static String nowIso() {
        return OffsetDateTime.now().toString();
    }

    // --- Response Builder ---

    /**
     * Builds a standard error response object to return to the client.
     * Automatically fills errorDetails with the exception message if null/blank.
     */
    private ResponseEntity<ErrorResponse> buildResponse(HttpStatus status,
                                                        String error,
                                                        String message,
                                                        HttpServletRequest request,
                                                        Object errorDetails) {
        String requestId = getOrGenerateRequestId(request);

        // Fallback: if no details provided, use message
        Object details = (errorDetails == null || (errorDetails instanceof String s && s.isBlank()))
                ? message
                : errorDetails;

        ErrorResponse body = ErrorResponse.of(
                status.value(),
                error,
                message,
                requestId,
                request.getRequestURL().toString(),
                nowIso(),
                details
        );

        return ResponseEntity.status(status)
                .header("X-Request-Id", requestId)
                .body(body);
    }

    // --- Custom Exception Handlers ---

    /**
     * Thrown when a patient with the given ID is not found (returns 404).
     */
    @ExceptionHandler(PatientNotFoundException.class)
    public ResponseEntity<ErrorResponse> handlePatientNotFound(PatientNotFoundException ex, HttpServletRequest request) {
        return buildResponse(ex.getStatus(), ex.getError(), ex.getMessage(), request, ex.getMessage());
    }

    /**
     * Thrown when a specific entity cannot be found in the database (returns 404).
     */
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleEntityNotFound(EntityNotFoundException ex, HttpServletRequest request) {
        return buildResponse(ex.getStatus(), ex.getError(), ex.getMessage(), request, ex.getMessage());
    }

    /**
     * Thrown when input or request data fails validation (returns 400 Bad Request).
     */
    @ExceptionHandler(DataValidationException.class)
    public ResponseEntity<ErrorResponse> handleDataValidation(DataValidationException ex, HttpServletRequest request) {
        return buildResponse(ex.getStatus(), ex.getError(), ex.getMessage(), request, ex.getMessage());
    }

    /**
     * Thrown when a user is authenticated but not allowed to perform an action (returns 403).
     */
    @ExceptionHandler(ForbiddenException.class)
    public ResponseEntity<ErrorResponse> handleForbidden(ForbiddenException ex, HttpServletRequest request) {
        return buildResponse(ex.getStatus(), ex.getError(), ex.getMessage(), request, ex.getMessage());
    }

    /**
     * Thrown for unexpected server-side errors (returns 500).
     */
    @ExceptionHandler(InternalServerErrorException.class)
    public ResponseEntity<ErrorResponse> handleInternalServerError(InternalServerErrorException ex, HttpServletRequest request) {
        return buildResponse(ex.getStatus(), ex.getError(), ex.getMessage(), request, ex.getMessage());
    }

    /**
     * Thrown when no data is found for a given query (returns 404).
     */
    @ExceptionHandler(NoDataFoundException.class)
    public ResponseEntity<ErrorResponse> handleNoDataFound(NoDataFoundException ex, HttpServletRequest request) {
        return buildResponse(ex.getStatus(), ex.getError(), ex.getMessage(), request, ex.getMessage());
    }

    /**
     * Thrown when a requested resource (entity, record, etc.) is not found (returns 404).
     */
    @ExceptionHandler(ResourcesNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFound(ResourcesNotFoundException ex, HttpServletRequest request) {
        return buildResponse(ex.getStatus(), ex.getError(), ex.getMessage(), request, ex.getMessage());
    }

    // --- Built-in / Common Exception Handlers ---

    /**
     * Thrown when an error occurs while accessing the database or data source (returns 500).
     */
    @ExceptionHandler(DataAccessException.class)
    public ResponseEntity<ErrorResponse> handleDataAccess(DataAccessException ex, HttpServletRequest request) {
        String mostSpecific = (ex.getMostSpecificCause() != null)
                ? ex.getMostSpecificCause().getMessage()
                : ex.getMessage();
        return buildResponse(HttpStatus.INTERNAL_SERVER_ERROR, "Data Access Error", mostSpecific, request, mostSpecific);
    }

    /**
     * Thrown when an HTTP request uses a method (GET, POST, etc.)
     * that is not supported by the targeted endpoint (returns 405).
     */
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ErrorResponse> handleMethodNotAllowed(HttpRequestMethodNotSupportedException ex, HttpServletRequest request) {
        return buildResponse(HttpStatus.METHOD_NOT_ALLOWED, "Method Not Allowed", "HTTP method not allowed.", request, ex.getMessage());
    }

    /**
     * Thrown by the JVM when code tries to call a method that does not exist at runtime
     * (e.g., version mismatch or wrong endpoint).
     */
    @ExceptionHandler(NoSuchMethodError.class)
    public ResponseEntity<ErrorResponse> handleNotFound(NoSuchMethodError ex, HttpServletRequest request) {
        return buildResponse(HttpStatus.NOT_FOUND, "Not Found", "Endpoint not found.", request, ex.getMessage());
    }

    // --- Fallback Handler ---

    /**
     * Fallback handler for all uncaught exceptions.
     * Ensures any unexpected error is returned as a 500 response.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleUnexpected(Exception ex, HttpServletRequest request) {
        // Here you can log stack trace with requestId for debugging
        return buildResponse(HttpStatus.INTERNAL_SERVER_ERROR, "Unexpected Error",
                "Something went wrong. Please try again later.", request, ex.getMessage());
    }
}
