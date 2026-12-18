package com.arcclash.backend.web;

import com.arcclash.backend.game.rules.GameRuleException;
import com.arcclash.backend.match.error.MatchDataCorruptionException;
import com.arcclash.backend.match.error.MatchProblem;
import com.arcclash.backend.match.error.MatchProblemException;
import com.arcclash.backend.practice.PracticeSetupException;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.TypeMismatchException;
import org.springframework.dao.ConcurrencyFailureException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.net.URI;
import java.util.stream.Collectors;

/**
 * RFC 9457 problem responses ({@code application/problem+json}) with an ArcClash {@code code}:
 * {@code type} is {@code urn:arcclash:problem:<code>}, {@code instance} is the request path.
 *
 * <p>Details are always fixed, client-safe texts that never echo request input: typed {@link MatchProblem}s and
 * {@link GameRuleException} violations carry their own; Spring MVC errors get generic texts that
 * never echo input; anything unexpected is a generic 500 whose cause is only logged. Exception
 * messages from other code are never returned.
 */
@RestControllerAdvice
public class ApiExceptionHandler extends ResponseEntityExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(ApiExceptionHandler.class);
    private static final String TYPE_PREFIX = "urn:arcclash:problem:";

    @ExceptionHandler(MatchProblemException.class)
    public ResponseEntity<ProblemDetail> handleMatchProblem(MatchProblemException exception, HttpServletRequest request) {
        MatchProblem problem = exception.problem();
        HttpStatus status = statusOf(problem);
        ResponseEntity.BodyBuilder response = ResponseEntity.status(status);
        if (status == HttpStatus.UNAUTHORIZED) {
            response.header(HttpHeaders.WWW_AUTHENTICATE, "Bearer");
        }
        return response.body(problem(status, problem.code(), problem.title(), problem.detail(), request));
    }

    @ExceptionHandler(GameRuleException.class)
    public ResponseEntity<ProblemDetail> handleRuleViolation(GameRuleException exception, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_CONTENT).body(problem(HttpStatus.UNPROCESSABLE_CONTENT,
                exception.violation().code(), "Rule violation", exception.violation().message(), request));
    }

    /** A Duel Lab configuration that real play cannot produce; the fixed text names only the caller's own input. */
    @ExceptionHandler(PracticeSetupException.class)
    public ResponseEntity<ProblemDetail> handlePracticeSetup(PracticeSetupException exception, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_CONTENT).body(problem(HttpStatus.UNPROCESSABLE_CONTENT,
                "invalid-practice-setup", "Invalid practice setup", exception.getMessage(), request));
    }

    /** A concurrent request changed the same match; database constraints or locks rejected this one. */
    @ExceptionHandler({DataIntegrityViolationException.class, ConcurrencyFailureException.class})
    public ResponseEntity<ProblemDetail> handleConcurrentUpdate(RuntimeException exception, HttpServletRequest request) {
        log.warn("Rejected a conflicting concurrent write: {}", exception.getClass().getSimpleName());
        MatchProblem problem = MatchProblem.CONCURRENT_UPDATE;
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(problem(HttpStatus.CONFLICT, problem.code(), problem.title(), problem.detail(), request));
    }

    @ExceptionHandler(MatchDataCorruptionException.class)
    public ResponseEntity<ProblemDetail> handleCorruption(MatchDataCorruptionException exception, HttpServletRequest request) {
        log.error("Corrupt match data", exception);
        return internalError(request);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ProblemDetail> handleUnexpected(Exception exception, HttpServletRequest request) {
        log.error("Unexpected error", exception);
        return internalError(request);
    }

    // --- Spring MVC errors: generic, input-free details ---------------------------------------------

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException exception,
                                                                  HttpHeaders headers, HttpStatusCode status,
                                                                  WebRequest request) {
        String fields = exception.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField()).distinct().sorted().collect(Collectors.joining(", "));
        ProblemDetail body = problem(HttpStatus.BAD_REQUEST, "invalid-request", "Invalid request",
                "Invalid or missing request fields: " + fields + ".", (String) null);
        return handleExceptionInternal(exception, body, headers, HttpStatus.BAD_REQUEST, request);
    }

    @Override
    protected ResponseEntity<Object> handleHttpMessageNotReadable(HttpMessageNotReadableException exception,
                                                                  HttpHeaders headers, HttpStatusCode status,
                                                                  WebRequest request) {
        ProblemDetail body = problem(HttpStatus.BAD_REQUEST, "malformed-request", "Malformed request",
                "The request body is not valid JSON for this endpoint.", (String) null);
        return handleExceptionInternal(exception, body, headers, HttpStatus.BAD_REQUEST, request);
    }

    @Override
    protected ResponseEntity<Object> handleTypeMismatch(TypeMismatchException exception, HttpHeaders headers,
                                                        HttpStatusCode status, WebRequest request) {
        String name = exception.getPropertyName() == null ? "parameter" : "'" + exception.getPropertyName() + "'";
        ProblemDetail body = problem(HttpStatus.BAD_REQUEST, "invalid-request", "Invalid request",
                "The value of " + name + " has the wrong format.", (String) null);
        return handleExceptionInternal(exception, body, headers, HttpStatus.BAD_REQUEST, request);
    }

    /**
     * Final step for every framework-generated problem: adds the ArcClash type and code. Spring sets
     * {@code instance} to the (URL-encoded) request path, as RFC 9457 intends; details never echo input.
     */
    @Override
    protected ResponseEntity<Object> createResponseEntity(Object body, HttpHeaders headers, HttpStatusCode statusCode,
                                                          WebRequest request) {
        ResponseEntity<Object> response = super.createResponseEntity(body, headers, statusCode, request);
        if (response.getBody() instanceof ProblemDetail detail) {
            if (detail.getProperties() == null || !detail.getProperties().containsKey("code")) {
                String code = switch (statusCode.value()) {
                    case 400 -> "invalid-request";
                    case 404 -> "not-found";
                    case 405 -> "method-not-allowed";
                    case 406 -> "not-acceptable";
                    case 415 -> "unsupported-media-type";
                    default -> "http-" + statusCode.value();
                };
                detail.setType(URI.create(TYPE_PREFIX + code));
                detail.setProperty("code", code);
            }
        }
        return response;
    }

    // --- helpers ------------------------------------------------------------------------------

    static HttpStatus statusOf(MatchProblem problem) {
        return switch (problem) {
            case MATCH_NOT_FOUND, DEVELOPMENT_CONTENT_UNAVAILABLE, ARENA_RUN_NOT_FOUND -> HttpStatus.NOT_FOUND;
            case PARTICIPANT_TOKEN_REQUIRED, PARTICIPANT_TOKEN_MALFORMED -> HttpStatus.UNAUTHORIZED;
            case IDEMPOTENCY_KEY_MALFORMED -> HttpStatus.BAD_REQUEST;
            case UNSUPPORTED_MATCH_MODE, IDEMPOTENCY_KEY_REUSED, CUSTOM_DECK_UNSUPPORTED, CPU_OPTIONS_UNSUPPORTED,
                 CPU_OPTION_UNKNOWN, ARENA_UNSUPPORTED, ARENA_CARD_NOT_OFFERED, ARENA_ABANDON_UNCONFIRMED ->
                    HttpStatus.UNPROCESSABLE_CONTENT;
            case LEGACY_MATCH, MATCH_FINISHED, WRONG_PHASE, STALE_POSITION, ALREADY_SUBMITTED,
                 CREATION_REPLAY_EXPIRED, CONCURRENT_UPDATE, ARENA_FINISHED, ENCOUNTER_IN_PROGRESS ->
                    HttpStatus.CONFLICT;
        };
    }

    private ResponseEntity<ProblemDetail> internalError(HttpServletRequest request) {
        return ResponseEntity.internalServerError().body(problem(HttpStatus.INTERNAL_SERVER_ERROR, "internal-error",
                "Internal error", "The request could not be completed because of a server error.", request));
    }

    private static ProblemDetail problem(HttpStatus status, String code, String title, String detail,
                                         HttpServletRequest request) {
        return problem(status, code, title, detail, request.getRequestURI());
    }

    private static ProblemDetail problem(HttpStatus status, String code, String title, String detail, String path) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(status, detail);
        problem.setType(URI.create(TYPE_PREFIX + code));
        problem.setTitle(title);
        problem.setProperty("code", code);
        if (path != null) {
            problem.setInstance(URI.create(path));
        }
        return problem;
    }
}
