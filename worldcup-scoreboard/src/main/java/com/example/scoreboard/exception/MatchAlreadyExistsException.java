package com.example.scoreboard.exception;

public class MatchAlreadyExistsException extends RuntimeException {

    public MatchAlreadyExistsException() {
        super("Match already exists");
    }
}