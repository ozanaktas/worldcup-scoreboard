
package com.example.scoreboard;

import com.example.scoreboard.service.InMemoryScoreBoard;
import com.example.scoreboard.service.ScoreBoard;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ScoreBoardTest {

    @Test
    void lifecycleTest() {

        ScoreBoard board = new InMemoryScoreBoard();

        board.startMatch("Spain","Brazil");
        board.updateScore("Spain","Brazil",3,1);

        assertEquals(1, board.getSummary().size());

        board.finishMatch("Spain","Brazil");

        assertTrue(board.getSummary().isEmpty());
    }
}
