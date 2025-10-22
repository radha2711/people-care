package com.care.people.exception;

import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.*;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestControllerAdvice
public class PeopleGlobalException {


    /**
     * This method generates or retrieves a unique request ID.
     * It checks if the `X-Request-Id` header is provided; if not, it generates a new UUID.
     *
     * @param request The WebRequest object containing the HTTP request details.
     * @return A unique request ID (either from the header or newly generated).
     */

    private String getOrGenerateRequestId(WebRequest request) {
        String id = request.getHeader("X-Request-Id");
        return (id == null || id.isBlank()) ? UUID.randomUUID().toString() : id;
    }

    /**
     * This method builds a response body as a map with all the details about the error.
     * It includes the HTTP status, error message, timestamp, request path, and any extra details.
     *
     * @param status The HTTP status code (e.g., 400, 404, 500).
     * @param error A short error label (e.g., "Not Found", "Bad Request").
     * @param message A detailed error message describing what went wrong.
     * @param path The request URL path that caused the error.
     * @param details Extra details about the exception.
     * @param requestId A unique request ID.
     * @return A map containing all the error details.
     */

    private Map<String, Object> buildBody(HttpStatus status, String error, String message, String path, Object details, String requestId) {
        Map<String, Object> body = new HashMap<>();
        body.put("status", status.value());
        body.put("error", error);
        body.put("message", message);
        body.put("requestId", requestId);
        body.put("path", path);
        body.put("timestamp", LocalDateTime.now().toString());
        body.put("details", details);
        return body;
    }

    /**
     * This method handles the PatientNotFoundException.
     * It catches this specific exception, builds the response body, and returns it.
     *
     * @param ex The thrown PatientNotFoundException.
     * @param request The WebRequest object containing the HTTP request details.
     * @return A ResponseEntity with a custom error response.
     */

    @ExceptionHandler(PatientNotFoundException.class)
    public ResponseEntity<Object> handlePatientNotFound(PatientNotFoundException ex, WebRequest request) {
        String path = request.getDescription(false).replace("uri=", "");
        String requestId = getOrGenerateRequestId(request);
        Map<String, Object> body = buildBody(ex.getStatus(), ex.getError(), ex.getMessage(), path, ex.getMessage(), requestId);
        return new ResponseEntity<>(body, ex.getStatus());
    }

    /**
     * This method handles the DataValidationException.
     * It catches this specific exception, builds the response body, and returns it.
     *
     * @param ex The thrown DataValidationException.
     * @param request The WebRequest object containing the HTTP request details.
     * @return A ResponseEntity with a custom error response.
     */

    @ExceptionHandler(DataValidationException.class)
    public ResponseEntity<Object> handleValidation(DataValidationException ex, WebRequest request) {
        String path = request.getDescription(false).replace("uri=", "");
        String requestId = getOrGenerateRequestId(request);
        Map<String, Object> body = buildBody(ex.getStatus(), ex.getError(), ex.getMessage(), path, ex.getMessage(), requestId);
        return new ResponseEntity<>(body, ex.getStatus());
    }

    /**
     * This method handles the ForbiddenException.
     * It catches this specific exception, builds the response body, and returns it.
     *
     * @param ex The thrown ForbiddenException.
     * @param request The WebRequest object containing the HTTP request details.
     * @return A ResponseEntity with a custom error response.
     */

    @ExceptionHandler(ForbiddenException.class)
    public ResponseEntity<Object> handleForbidden(ForbiddenException ex, WebRequest request) {
        String path = request.getDescription(false).replace("uri=", "");
        String requestId = getOrGenerateRequestId(request);
        Map<String, Object> body = buildBody(ex.getStatus(), ex.getError(), ex.getMessage(), path, ex.getMessage(), requestId);
        return new ResponseEntity<>(body, ex.getStatus());
    }

    /**
     * This method handles the NoDataFoundException.
     * It catches this specific exception, builds the response body, and returns it.
     *
     * @param ex The thrown NoDataFoundException.
     * @param request The WebRequest object containing the HTTP request details.
     * @return A ResponseEntity with a custom error response.
     */

    @ExceptionHandler(NoDataFoundException.class)
    public ResponseEntity<Object> handleNoData(NoDataFoundException ex, WebRequest request) {
        String path = request.getDescription(false).replace("uri=", "");
        String requestId = getOrGenerateRequestId(request);
        Map<String, Object> body = buildBody(ex.getStatus(), ex.getError(), ex.getMessage(), path, ex.getMessage(), requestId);
        return new ResponseEntity<>(body, ex.getStatus());
    }

    /**
     * This method handles DataAccessException, which typically occurs when interacting with a database.
     * It catches the exception, builds the response body with the error details, and returns it.
     *
     * @param ex The thrown DataAccessException.
     * @param request The WebRequest object containing the HTTP request details.
     * @return A ResponseEntity with a custom error response.
     */

    @ExceptionHandler(DataAccessException.class)
    public ResponseEntity<Object> handleDataAccess(DataAccessException ex, WebRequest request) {
        String rootCause = (ex.getMostSpecificCause() != null) ? ex.getMostSpecificCause().getMessage() : ex.getMessage();
        String path = request.getDescription(false).replace("uri=", "");
        String requestId = getOrGenerateRequestId(request);
        Map<String, Object> body = buildBody(HttpStatus.INTERNAL_SERVER_ERROR, "Data Access Error", rootCause, path, rootCause, requestId);
        return new ResponseEntity<>(body, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    /**
     * This method handles the HttpRequestMethodNotSupportedException, which occurs when the HTTP method (GET, POST, etc.)
     * is not supported for the requested resource.
     *
     * @param ex The thrown HttpRequestMethodNotSupportedException.
     * @param request The WebRequest object containing the HTTP request details.
     * @return A ResponseEntity with a custom error response.
     */

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<Object> handleMethodNotAllowed(HttpRequestMethodNotSupportedException ex, WebRequest request) {
        String path = request.getDescription(false).replace("uri=", "");
        String requestId = getOrGenerateRequestId(request);
        Map<String, Object> body = buildBody(HttpStatus.METHOD_NOT_ALLOWED, "Method Not Allowed", "Invalid HTTP method", path, ex.getMessage(), requestId);
        return new ResponseEntity<>(body, HttpStatus.METHOD_NOT_ALLOWED);
    }

    @ExceptionHandler(DuplicateMobileException.class)
    public ResponseEntity<Map<String,Object>> handleDuplicateMobile(DuplicateMobileException ex) {
        Map<String,Object> body = new HashMap<>();
        body.put("status", 409);
        body.put("error", "Conflict");
        body.put("message", ex.getMessage());
      //  body.put("existingPatientId", ex.getExistingPatientId());
        return ResponseEntity.status(409).body(body);
    }

    // Safety net for DB race: unique key violation after pre-check
//    @ExceptionHandler(org.springframework.dao.DataIntegrityViolationException.class)
//    public ResponseEntity<Map<String,Object>> handleUniqueViolation(DataIntegrityViolationException ex) {
//        Map<String,Object> body = new HashMap<>();
//        body.put("status", 409);
//        body.put("error", "Conflict");
//        body.put("message", "Mobile already registered");
//        return ResponseEntity.status(409).body(body);
//    }



    /**
     * This method handles any generic Exception that is not explicitly handled by the other methods.
     * If the request path starts with "/v3/api-docs" or "/swagger-ui", it simply rethrows the exception.
     * Otherwise, it constructs a generic error response.
     *
     * @param ex The thrown Exception.
     * @param request The WebRequest object containing the HTTP request details.
     * @return A ResponseEntity with a custom error response.
     * @throws Exception If the path matches "/v3/api-docs" or "/swagger-ui", the exception is rethrown.
     */

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleGeneric(Exception ex, WebRequest request) throws Exception {
        String path = request.getDescription(false).replace("uri=", "");
        String requestId = getOrGenerateRequestId(request);

        /**
         * If the request is related to Swagger or API docs, rethrow the exception
         */

        if (path.startsWith("/v3/api-docs") || path.startsWith("/swagger-ui")) {
            throw ex;
        }

        Map<String, Object> body = buildBody(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Internal Server Error",
                "Something went wrong. Please contact support.",
                path,
                ex.getMessage(),
                requestId
        );
        return new ResponseEntity<>(body, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
