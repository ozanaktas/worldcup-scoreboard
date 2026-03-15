package com.example.scoreboard;

import com.example.scoreboard.exception.InvalidMatchException;
import com.example.scoreboard.validation.MatchValidator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MatchValidatorTest {

    @Test
    void shouldThrowIfTeamNull() {

        assertThrows(
                InvalidMatchException.class,
                () -> MatchValidator.validateTeams(null, "Brazil")
        );
    }

    @Test
    void shouldThrowIfTeamBlank() {

        assertThrows(
                InvalidMatchException.class,
                () -> MatchValidator.validateTeams("", "Brazil")
        );

        assertThrows(
                InvalidMatchException.class,
                () -> MatchValidator.validateTeams("Spain", " ")
        );
    }

    @Test
    void shouldThrowIfSameTeam() {

        assertThrows(
                InvalidMatchException.class,
                () -> MatchValidator.validateTeams("Spain", "Spain")
        );
    }

    @Test
    void shouldThrowIfNegativeScore() {

        assertThrows(
                InvalidMatchException.class,
                () -> MatchValidator.validateScore(-1, 0)
        );

        assertThrows(
                InvalidMatchException.class,
                () -> MatchValidator.validateScore(0, -1)
        );
    }
}