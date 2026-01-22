package io.axiom.api.exception;

import io.axiom.api.dto.ErrorResponse;
import io.axiom.application.exception.ProjectNotFoundException;
import io.axiom.application.exception.RoadmapNotFoundException;
import io.axiom.application.exception.ValidationException;
import jakarta.validation.ConstraintViolationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.ServletWebRequest;
import org.springframework.web.context.request.WebRequest;

/**
 * Global exception handler for REST API.
 * Provides consistent error responses across all endpoints.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(GlobalExceptionHandler.class);

    /**
     * Handles ProjectNotFoundException.
     *
     * @param ex exception
     * @param request web request
     * @return error response
     */
    @ExceptionHandler(ProjectNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleProjectNotFoundException(
            final ProjectNotFoundException ex,
            final WebRequest request) {
        LOGGER.warn("Project not found: {}", ex.getMessage());
        final ErrorResponse error = new ErrorResponse(
                ex.getMessage(),
                "PROJECT_NOT_FOUND",
                getRequestPath(request));
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    /**
     * Handles RoadmapNotFoundException.
     *
     * @param ex exception
     * @param request web request
     * @return error response
     */
    @ExceptionHandler(RoadmapNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleRoadmapNotFoundException(
            final RoadmapNotFoundException ex,
            final WebRequest request) {
        LOGGER.warn("Roadmap not found: {}", ex.getMessage());
        final ErrorResponse error = new ErrorResponse(
                ex.getMessage(),
                "ROADMAP_NOT_FOUND",
                getRequestPath(request));
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    /**
     * Handles ValidationException.
     *
     * @param ex exception
     * @param request web request
     * @return error response
     */
    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(
            final ValidationException ex,
            final WebRequest request) {
        LOGGER.error("Validation error: {}", ex.getMessage(), ex);
        final ErrorResponse error = new ErrorResponse(
                ex.getMessage(),
                "VALIDATION_ERROR",
                getRequestPath(request));
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    /**
     * Handles IllegalArgumentException.
     *
     * @param ex exception
     * @param request web request
     * @return error response
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleIllegalArgumentException(
            final IllegalArgumentException ex,
            final WebRequest request) {
        LOGGER.warn("Invalid argument: {}", ex.getMessage());
        final ErrorResponse error = new ErrorResponse(
                ex.getMessage(),
                "INVALID_ARGUMENT",
                getRequestPath(request));
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    /**
     * Handles validation errors from @Valid annotations.
     *
     * @param ex exception
     * @param request web request
     * @return error response
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleMethodArgumentNotValidException(
            final MethodArgumentNotValidException ex,
            final WebRequest request) {
        final StringBuilder message = new StringBuilder("Validation failed: ");
        for (final FieldError error : ex.getBindingResult().getFieldErrors()) {
            message.append(error.getField())
                    .append(" - ")
                    .append(error.getDefaultMessage())
                    .append("; ");
        }
        LOGGER.warn("Validation failed: {}", message);
        final ErrorResponse error = new ErrorResponse(
                message.toString(),
                "VALIDATION_FAILED",
                getRequestPath(request));
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    /**
     * Handles ConstraintViolationException.
     *
     * @param ex exception
     * @param request web request
     * @return error response
     */
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorResponse> handleConstraintViolationException(
            final ConstraintViolationException ex,
            final WebRequest request) {
        LOGGER.warn("Constraint violation: {}", ex.getMessage());
        final ErrorResponse error = new ErrorResponse(
                ex.getMessage(),
                "CONSTRAINT_VIOLATION",
                getRequestPath(request));
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    /**
     * Handles all other exceptions.
     *
     * @param ex exception
     * @param request web request
     * @return error response
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(
            final Exception ex,
            final WebRequest request) {
        LOGGER.error("Unexpected error", ex);
        final ErrorResponse error = new ErrorResponse(
                "An unexpected error occurred",
                "INTERNAL_ERROR",
                getRequestPath(request));
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }

    /**
     * Gets the request path from WebRequest.
     *
     * @param request web request
     * @return request path
     */
    private String getRequestPath(final WebRequest request) {
        if (request instanceof ServletWebRequest) {
            return ((ServletWebRequest) request).getRequest().getRequestURI();
        }
        return "unknown";
    }
}
