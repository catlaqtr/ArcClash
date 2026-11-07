package com.arcclash.backend.match.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class MatchDraftExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String,String> handleInvalidArgument(IllegalArgumentException exception){
        return Map.of("error",exception.getMessage());

    }

    @ExceptionHandler(MatchStateConflictException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String,String> handleMatchConflict(MatchStateConflictException exception){
        return Map.of("error",exception.getMessage());
    }

}
