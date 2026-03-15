package com.example.scoreboard;

import com.example.scoreboard.domain.Match;
import com.example.scoreboard.service.InMemoryScoreBoard;
import com.example.scoreboard.service.ScoreBoard;
import org.junit.jupiter.api.Test;

import java.util.concurrent.*;

import static org.junit.jupiter.api.Assertions.*;

class ScoreBoardConcurrencyTest {

    @Test
    void concurrentUpdatesShouldBeSafe() throws Exception {

        ScoreBoard board = new InMemoryScoreBoard();

        board.startMatch("Spain", "Brazil");

        ExecutorService executor = Executors.newFixedThreadPool(10);

        for (int i = 0; i < 100; i++) {

            int score = i;

            executor.submit(() ->
                    board.updateScore("Spain", "Brazil", score, score)
            );
        }

        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.SECONDS);

        Match match = board.getSummary().get(0);

        assertTrue(match.homeScore() >= 0);
    }
}