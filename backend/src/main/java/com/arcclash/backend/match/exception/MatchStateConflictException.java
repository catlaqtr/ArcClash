package com.arcclash.backend.match.exception;

public class MatchStateConflictException extends RuntimeException{

    public MatchStateConflictException(String message){
        super(message);
    }
}
