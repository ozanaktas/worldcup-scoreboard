package com.example.scoreboard;

import com.example.scoreboard.domain.Match;
import com.example.scoreboard.service.InMemoryScoreBoard;
import com.example.scoreboard.service.ScoreBoard;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SummaryOrderingTest {

    @Test
    void shouldOrderByTotalScoreThenStartTime() {

        ScoreBoard board = new InMemoryScoreBoard();

        board.startMatch("Mexico", "Canada");
        board.startMatch("Spain", "Brazil");
        board.startMatch("Germany", "France");

        board.updateScore("Mexico", "Canada", 0, 5);
        board.updateScore("Spain", "Brazil", 10, 2);
        board.updateScore("Germany", "France", 2, 2);

        List<Match> summary = board.getSummary();

        assertEquals("Spain", summary.get(0).id().home());
        assertEquals("Mexico", summary.get(1).id().home());
        assertEquals("Germany", summary.get(2).id().home());
    }
}