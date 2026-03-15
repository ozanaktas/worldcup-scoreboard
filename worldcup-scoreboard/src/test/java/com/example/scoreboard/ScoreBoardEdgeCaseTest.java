package com.example.scoreboard;

import com.example.scoreboard.exception.MatchAlreadyExistsException;
import com.example.scoreboard.exception.MatchNotFoundException;
import com.example.scoreboard.service.InMemoryScoreBoard;
import com.example.scoreboard.service.ScoreBoard;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ScoreBoardEdgeCaseTest {

    ScoreBoard board;

    @BeforeEach
    void setup() {
        board = new InMemoryScoreBoard();
    }

    @Test
    void shouldThrowWhenDuplicateMatch() {

        board.startMatch("Spain", "Brazil");

        assertThrows(
                MatchAlreadyExistsException.class,
                () -> board.startMatch("Spain", "Brazil")
        );
    }

    @Test
    void shouldThrowWhenUpdatingNonExistingMatch() {

        assertThrows(
                MatchNotFoundException.class,
                () -> board.updateScore("Spain", "Brazil", 1, 1)
        );
    }

    @Test
    void shouldThrowWhenFinishingNonExistingMatch() {

        assertThrows(
                MatchNotFoundException.class,
                () -> board.finishMatch("Spain", "Brazil")
        );
    }
}