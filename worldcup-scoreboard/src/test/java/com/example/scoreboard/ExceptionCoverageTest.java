package com.example.scoreboard;

import com.example.scoreboard.exception.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExceptionCoverageTest {

    @Test
    void matchAlreadyExistsException() {

        MatchAlreadyExistsException ex =
                new MatchAlreadyExistsException();

        assertEquals("Match already exists", ex.getMessage());
    }

    @Test
    void matchNotFoundException() {

        MatchNotFoundException ex =
                new MatchNotFoundException();

        assertEquals("Match not found", ex.getMessage());
    }

    @Test
    void invalidMatchException() {

        InvalidMatchException ex =
                new InvalidMatchException("error");

        assertEquals("error", ex.getMessage());
    }
}