package com.arcclash.backend.web;

import com.arcclash.backend.match.exception.MatchDataCorruptionException;
import com.arcclash.backend.match.exception.MatchNotFoundException;
import com.arcclash.backend.match.exception.MatchStateConflictException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.Map;
import java.util.stream.Collectors;

/**
 * Maps exceptions to JSON error responses of the form {@code {"error": "..."}}.
 *
 * <p>Error messages must never leak hidden game state or internals. Messages written by
 * ArcClash code are client-safe by convention and are returned as-is; messages from the JDK or
 * libraries are replaced with a generic text. Exceptions not handled here fall through to
 * Spring Boot's default error response, which does not include exception messages.
 *
 * <p>The origin check on {@link IllegalArgumentException}/{@link IllegalStateException} is a
 * defensive stop-gap. The PvE API redesign should replace it with typed, client-safe API
 * exceptions (e.g. RFC 9457 problem details).
 */
@RestControllerAdvice
public class ApiExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(ApiExceptionHandler.class);
    private static final String APPLICATION_PACKAGE = "com.arcclash.";

    @ExceptionHandler(MatchNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, String> handleNotFound(MatchNotFoundException exception) {
        return error(exception.getMessage());
    }

    @ExceptionHandler(MatchStateConflictException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String, String> handleConflict(MatchStateConflictException exception) {
        return error(exception.getMessage());
    }

    /** Game-rule state violations (wrong phase, already used, already finished). */
    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<Map<String, String>> handleIllegalState(
            IllegalStateException exception) {
        if (isApplicationException(exception)) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(error(exception.getMessage()));
        }
        log.error("Unexpected illegal state", exception);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(error("internal server error"));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> handleIllegalArgument(IllegalArgumentException exception) {
        if (isApplicationException(exception)) {
            return error(exception.getMessage());
        }
        log.debug("Rejected request with a library-level invalid argument", exception);
        return error("invalid request");
    }

    /** A concurrent request already made the same change; the unique constraint rejected this one. */
    @ExceptionHandler(DataIntegrityViolationException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String, String> handleDataIntegrityViolation(DataIntegrityViolationException exception) {
        log.warn("Rejected conflicting write: {}", exception.getMostSpecificCause().getMessage());
        return error("the request conflicts with the current match state; reload and try again");
    }

    @ExceptionHandler(MatchDataCorruptionException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Map<String, String> handleCorruption(MatchDataCorruptionException exception) {
        log.error("Corrupt match data", exception);
        return error("internal server error");
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> handleUnreadableBody(HttpMessageNotReadableException exception) {
        return error("malformed request body");
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> handleInvalidBody(MethodArgumentNotValidException exception) {
        String details = exception.getBindingResult().getFieldErrors().stream()
                .map(fieldError -> fieldError.getField() + " " + fieldError.getDefaultMessage())
                .sorted()
                .collect(Collectors.joining("; "));
        return error(details.isEmpty() ? "invalid request body" : details);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> handleTypeMismatch(MethodArgumentTypeMismatchException exception) {
        return error("invalid value for '" + exception.getName() + "'");
    }

    private static Map<String, String> error(String message) {
        return Map.of("error", message);
    }

    /** True if the exception was thrown by ArcClash code rather than the JDK or a library. */
    private static boolean isApplicationException(Throwable exception) {
        StackTraceElement[] trace = exception.getStackTrace();
        return trace.length > 0 && trace[0].getClassName().startsWith(APPLICATION_PACKAGE);
    }
}
